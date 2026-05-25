package com.example.webframework;

import java.io.*;
import java.net.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.logging.Level;
import java.util.logging.Logger;

public class HttpServer {

    private static final Logger LOGGER = Logger.getLogger(HttpServer.class.getName());
    private static final int PORT = 8080;
    private static HttpServer instance;
    private boolean running;
    private ServerSocket serverSocket;

    private HttpServer() {
    }

    public static HttpServer getInstance() {
        if (instance == null) {
            instance = new HttpServer();
        }
        return instance;
    }

    public void start() {
        try {
            serverSocket = new ServerSocket(PORT);
            running = true;
            LOGGER.info("Server started. Listening on port " + PORT + "...");

            while (running) {
                try {
                    Socket clientSocket = serverSocket.accept();
                    handleClient(clientSocket);
                } catch (IOException e) {
                    if (running) {
                        LOGGER.log(Level.SEVERE, "Accept failed.", e);
                    }
                }
            }
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Could not listen on port: " + PORT, e);
            System.exit(1);
        }
    }

    public void stop() {
        running = false;
        try {
            if (serverSocket != null) {
                serverSocket.close();
            }
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error closing server socket.", e);
        }
    }

    private void handleClient(Socket clientSocket) {
        try (
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                BufferedOutputStream dataOut = new BufferedOutputStream(clientSocket.getOutputStream())) {
            String inputLine = in.readLine();
            if (inputLine == null)
                return;

            LOGGER.info("Received: " + inputLine);

            String[] requestTokens = inputLine.split(" ");
            if (requestTokens.length < 3)
                return;
            String method = requestTokens[0];
            String uriStr = requestTokens[1];
            while ((inputLine = in.readLine()) != null && !inputLine.isEmpty()) {
            }
            URI uri;
            try {
                uri = new URI(uriStr);
            } catch (URISyntaxException e) {
                sendErrorResponse(out, 400, "Bad Request");
                return;
            }
            String path = uri.getPath();
            String query = uri.getQuery();
            if (MicroSpark.hasRoute(path) && "GET".equalsIgnoreCase(method)) {
                handleApiRoute(path, query, out);
            } else {
                handleStaticFile(path, out, dataOut);
            }
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error handling client connection.", e);
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                LOGGER.log(Level.SEVERE, "Error closing client socket.", e);
            }
        }
    }

    private void handleApiRoute(String path, String query, PrintWriter out) {
        Route route = MicroSpark.getRoute(path);
        Request req = new Request(path, query);
        Response res = new Response();
        try {
            String responseBody = route.handle(req, res);
            out.print("HTTP/1.1 200 OK\r\n");
            out.print("Content-Type: " + res.type() + "\r\n");
            out.print("\r\n");
            if (responseBody != null) {
                out.print(responseBody);
            }
            out.flush();
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error executing route handler", e);
            sendErrorResponse(out, 500, "Internal Server Error");
        }
    }

    private void handleStaticFile(String path, PrintWriter out, BufferedOutputStream dataOut) throws IOException {
        Path filePath = Paths.get(MicroSpark.getStaticFolder(), path).toAbsolutePath();
        if (path.equals("/")) {
            path = "/index.html";
        }
        try {
            if (Files.exists(filePath) && !Files.isDirectory(filePath)) {
                String contentType = getContentType(filePath);
                byte[] fileData = Files.readAllBytes(filePath);
                out.print("HTTP/1.1 200 OK\r\n");
                out.print("Content-Type: " + contentType + "\r\n");
                out.print("Content-Length: " + fileData.length + "\r\n");
                out.print("\r\n");
                out.flush();
                dataOut.write(fileData, 0, fileData.length);
                dataOut.flush();
            } else {
                sendErrorResponse(out, 404, "Not Found");
            }
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error reading static file", e);
            sendErrorResponse(out, 500, "Internal Server Error");
        }
    }

    private String getContentType(Path filePath) {
        String fileName = filePath.getFileName().toString();
        if (fileName.endsWith(".html") || fileName.endsWith(".htm"))
            return "text/html";
        if (fileName.endsWith(".css"))
            return "text/css";
        if (fileName.endsWith(".js"))
            return "application/javascript";
        if (fileName.endsWith(".png"))
            return "image/png";
        if (fileName.endsWith(".jpg") || fileName.endsWith(".jpeg"))
            return "image/jpeg";
        if (fileName.endsWith(".gif"))
            return "image/gif";
        return "application/octet-stream";
    }

    private void sendErrorResponse(PrintWriter out, int statusCode, String message) {
        out.print("HTTP/1.1 " + statusCode + " " + message + "\r\n");
        out.print("Content-Type: text/html\r\n");
        out.print("\r\n");
        out.print("<html><body><h1>" + statusCode + " " + message + "</h1></body></html>");
        out.flush();
    }
}

package com.example.app;

import com.example.webframework.HttpServer;
import static com.example.webframework.MicroSpark.*;

public class App {
    public static void main(String[] args) {
        staticfiles("src/main/resources/webroot");
        get("/hello", (req, resp) -> "Hello " + req.getValues("name"));
        get("/pi", (req, resp) -> String.valueOf(Math.PI));
        HttpServer.getInstance().start();
    }
}

# Web Framework for REST Services and Static File Management

**Author:** Tomas Felipe Ramirez Alvarez

## Objective

This project transforms a basic web server into a functional framework that supports the development of web applications with REST services and static file management. The goal is to provide developers with tools to define API routes using lambda functions, extract query values from requests, and specify the location of static files.

## Scope and Features

### 1. `get()` Method for REST Services

The framework implements a `get()` method that allows developers to define REST services declaratively using lambda functions.

**Example Usage:**
```java
get("/hello", (req, res) -> "Hello world!");
```
This feature simplifies route creation by mapping URLs to lambda expressions that handle requests and responses.

### 2. Query Parameter Extraction

A mechanism has been developed to extract query parameters from incoming requests, making them accessible within REST services.

**Example Usage:**
```java
get("/hello", (req, res) -> "Hello " + req.getValues("name"));
```
This facilitates the creation of dynamic and parameterized services.

### 3. Static File Location Specification

A `staticfiles()` method has been introduced to define the folder where static files (HTML, CSS, JavaScript, etc.) are located.

**Example Usage:**
```java
staticfiles("webroot/public");
```
The framework will look for files in the specified directory (e.g., `target/classes/webroot/public`), making it easier to organize static resources.

## Architecture

The framework consists of the following main classes:

-   **`MicroSpark`**: Acts as the main facade of the framework. It provides the static methods (`get`, `staticfiles`) that developers use to configure their applications.
-   **`HttpServer`**: This is the server engine that listens for incoming HTTP requests. It is responsible for reading the request, delegating it to the corresponding route handler, or serving a static file.
-   **`Request`**: Models an incoming HTTP request, providing access to the URI, method, and query parameters.
-   **`Response`**: Models the HTTP response that will be sent to the client.
-   **`Route`**: A functional interface that represents the action to be executed for a specific route.

## How to Compile and Run the Project

This project is built with Maven and requires Java 11 or higher.

### 1. Clone the Repository

```bash
git clone <GitHub-repository-URL>
cd <project-name>
```

### 2. Compile the Project

Use Maven to compile the source code and package the application. This command will also run the tests.

```bash
mvn clean install
```

### 3. Run the Example Application

The project includes an `App.java` class that demonstrates how to use the framework. To run it, use the following command:

```bash
mvn compile exec:java
```
The server will start and listen on port `8080`.

## Example Usage

The following example code starts a web server that serves static files from the `webroot` folder and defines two REST services.

```java
public static void main(String[] args) {
    staticfiles("/webroot");

    get("/hello", (req, resp) -> "Hello " + req.getValues("name"));

    get("/pi", (req, resp) -> {
        return String.valueOf(Math.PI); 
    });
}
```

### Endpoint-Tests

Once the application is running, you can test it with the following URLs:

-   **Static Files:**
    -   `http://localhost:8080/index.html`

-   **REST Services:**
    -   `http://localhost:8080/App/hello?name=tomas`
    -   `http://localhost:8080/App/pi`

## Testing

The project includes unit tests to validate the framework's functionality. To run the tests manually, you can use the following Maven command:

```bash
mvn test
```

## Evidence
- ![alt text](Imagenes/1.jpg) 
- ![alt text](Imagenes/2.jpg) 
- ![alt text](Imagenes/3.jpg) 
- ![alt text](Imagenes/4.jpg)
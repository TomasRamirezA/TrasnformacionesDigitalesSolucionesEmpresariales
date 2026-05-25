package com.example.webframework;


@FunctionalInterface
public interface Route {

    String handle(Request req, Response res);
}

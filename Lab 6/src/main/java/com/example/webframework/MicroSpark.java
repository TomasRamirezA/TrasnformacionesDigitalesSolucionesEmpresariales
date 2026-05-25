package com.example.webframework;

import java.util.HashMap;
import java.util.Map;

public class MicroSpark {
    private static Map<String, Route> routes = new HashMap<>();
    private static String staticFolder = "target/classes/webroot";

    public static void get(String path, Route route) {
        routes.put(path, route);
    }

    public static void staticfiles(String folder) {
        if (folder != null) {
            staticFolder = folder;
        }
    }

    public static String getStaticFolder() {
        return staticFolder;
    }

    public static boolean hasRoute(String path) {
        return routes.containsKey(path);
    }

    public static Route getRoute(String path) {
        return routes.get(path);
    }
}

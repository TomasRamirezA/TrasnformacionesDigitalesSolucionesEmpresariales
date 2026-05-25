package com.example.webframework;

import java.util.HashMap;
import java.util.Map;

public class Request {
    private String path;
    private Map<String, String> queryParams;

    public Request(String path, String query) {
        this.path = path;
        this.queryParams = new HashMap<>();
        parseQuery(query);
    }

    private void parseQuery(String query) {
        if (query != null && !query.isEmpty()) {
            for (String pair : query.split("&")) {
                int idx = pair.indexOf("=");
                if (idx > 0) {
                    queryParams.put(pair.substring(0, idx), pair.substring(idx + 1));
                }
            }
        }
    }

    public String getValues(String param) {
        return queryParams.get(param);
    }

    public String getPath() {
        return path;
    }
}

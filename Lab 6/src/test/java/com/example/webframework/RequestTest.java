package com.example.webframework;

import org.junit.Test;
import static org.junit.Assert.*;

public class RequestTest {

    @Test
    public void testQueryStringParsing() {
        Request req = new Request("/hello", "name=Tomas&age=25");

        assertEquals("/hello", req.getPath());
        assertEquals("Tomas", req.getValues("name"));
        assertEquals("25", req.getValues("age"));
    }

    @Test
    public void testEmptyQueryString() {
        Request req = new Request("/pi", null);

        assertEquals("/pi", req.getPath());
        assertNull(req.getValues("nonexistent"));
    }

    @Test
    public void testMissingValueInQuery() {
        Request req = new Request("/test", "flag=&enabled=true");

        assertEquals("/test", req.getPath());
        assertEquals("", req.getValues("flag"));
        assertEquals("true", req.getValues("enabled"));
    }
}

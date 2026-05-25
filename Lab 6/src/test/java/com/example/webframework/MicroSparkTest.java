package com.example.webframework;

import org.junit.Test;
import static org.junit.Assert.*;

public class MicroSparkTest {

    @Test
    public void testRouteRegistration() {
        MicroSpark.get("/test", (req, res) -> "Test Response");

        assertTrue(MicroSpark.hasRoute("/test"));
        assertFalse(MicroSpark.hasRoute("/nonexistent"));

        Route route = MicroSpark.getRoute("/test");
        assertNotNull(route);
        assertEquals("Test Response", route.handle(new Request("/test", null), new Response()));
    }

    @Test
    public void testStaticFolderConfiguration() {
        assertEquals("target/classes/webroot", MicroSpark.getStaticFolder()); // default

        MicroSpark.staticfiles("public");
        assertEquals("public", MicroSpark.getStaticFolder());
    }
}

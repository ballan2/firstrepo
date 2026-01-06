package org.example;

import org.junit.Test;
import static org.junit.Assert.*; //brings in assertEquals, assertTrue, etc.


public class AppTest {

    @Test
    public void testMessage() {
        // Simple assertion
        assertEquals("Hello", "Hello");
    }
}
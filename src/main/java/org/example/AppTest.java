package org.example;

import org.junit.Test;
import static org.junit.Assert.*; //brings in assertEquals, assertTrue, etc.


public class AppTest {

    @Test
    public void testMessage() {
        if (1 == 1) {   // ✅ use curly braces
            System.out.println("This is true");
        }

    }
}
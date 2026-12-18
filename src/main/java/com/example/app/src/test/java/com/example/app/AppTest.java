

package com.example.app;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {

    @Test
    public void testAddition() {
        assertEquals(10, App.add(5, 5));
    }

    @Test
    public void testAdditionWithZero() {
        assertEquals(5, App.add(5, 0));
    }
}

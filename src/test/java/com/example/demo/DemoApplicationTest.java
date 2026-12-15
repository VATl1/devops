package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DemoApplicationTest {

    @Test
    void helloReturnsGreeting() {
        assertTrue(new DemoApplication().hello().startsWith("Hello"));
    }
}

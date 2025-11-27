package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OddTest {

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
    }

    @Test

    void isOdd() {
        assertFalse(new Main().isOdd(2));
    }

    @Test

    void isNotOdd() {
        assertTrue(new Main().isOdd(3), "Неправильное нечетное");
    }
}
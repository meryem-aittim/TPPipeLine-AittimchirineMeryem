package com.tp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class CalculatriceTest {

    private final Calculatrice calc = new Calculatrice();

    @Test
    void testAddition() {
        assertEquals(8, calc.addition(5, 3));
    }

    @Test
    void testSoustraction() {
        assertEquals(2, calc.soustraction(5, 3));
    }
}
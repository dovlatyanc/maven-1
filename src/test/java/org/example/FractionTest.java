package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FractionTest {

    @Test
    void testConstructor() {
        Fraction f = new Fraction(0, 5);
        assertEquals(0, f.getNumerator());
        assertEquals(1, f.getDenominator());
    }
    @Test
    void plus() {
        Fraction a = new Fraction(1, 2);
        Fraction b = new Fraction(2, 3);
        Fraction result = a.plus(b);
        assertEquals(new Fraction(7, 6), result);
    }

    @Test
    void minus() {
        Fraction a = new Fraction(1, 2);
        Fraction b = new Fraction(2, 3);
        Fraction result = a.minus(b);
        assertEquals(new Fraction(1, 2), result);
    }

    @Test
    void multiply() {
    }

    @Test
    void divide() {
    }

    @Test
    void getNumerator() {
    }

    @Test
    void getDenominator() {
    }

    @Test
    void setNumerator() {
    }

    @Test
    void setDenominator() {
    }

    @Test
    void testToString() {
    }

    @Test
    void testEquals() {
    }
}
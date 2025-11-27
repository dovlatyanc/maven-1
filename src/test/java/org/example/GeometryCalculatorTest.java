package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class GeometryCalculatorTest {

    private GeometryCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new GeometryCalculator();
    }

    @Test
    @DisplayName("Тест площади треугольника")
    void testTriangleArea() {
        assertEquals(6.0, calculator.calculateTriangleArea(4.0, 3.0), 0.001);
        assertEquals(12.5, calculator.calculateTriangleArea(5.0, 5.0), 0.001);
    }

    @Test
    @DisplayName("Тест площади прямоугольника")
    void testRectangleArea() {
        assertEquals(20.0, calculator.calculateRectangleArea(4.0, 5.0), 0.001);
        assertEquals(16.0, calculator.calculateRectangleArea(4.0, 4.0), 0.001); // квадрат как частный случай
    }

    @Test
    @DisplayName("Тест площади квадрата")
    void testSquareArea() {
        assertEquals(25.0, calculator.calculateSquareArea(5.0), 0.001);
        assertEquals(0.25, calculator.calculateSquareArea(0.5), 0.001);
    }

    @Test
    @DisplayName("Тест площади ромба")
    void testRhombusArea() {
        assertEquals(24.0, calculator.calculateRhombusArea(6.0, 8.0), 0.001);
        assertEquals(12.5, calculator.calculateRhombusArea(5.0, 5.0), 0.001);
    }

    @Test
    @DisplayName("Проверка исключений для отрицательных значений")
    void testNegativeValues() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateTriangleArea(-1, 3));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateRectangleArea(4, -2));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateSquareArea(-3));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateRhombusArea(4, -2));
    }

    @Test
    @DisplayName("Проверка нулевых значений")
    void testZeroValues() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateTriangleArea(0, 3));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateRectangleArea(4, 0));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateSquareArea(0));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateRhombusArea(0, 5));
    }
}
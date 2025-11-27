package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class CurrencyConverterTest {

    private CurrencyConverter converter;

    @BeforeEach
    void setUp() {
        converter = new CurrencyConverter();
    }

    @Test
    @DisplayName("Конвертация долларов в евро")
    void testUSDToEUR() {
        assertEquals(92.0,
                converter.convert("USD", "EUR", 100.0), 0.01);
        assertEquals(46.0,
                converter.convert("USD", "EUR", 50.0), 0.01);
    }

    @Test
    @DisplayName("Конвертация евро в доллары")
    void testEURToUSD() {
        assertEquals(108.70,
                converter.convert("EUR", "USD", 100.0), 0.01);
        assertEquals(54.35,
                converter.convert("EUR", "USD", 50.0), 0.01);
    }

    @Test
    @DisplayName("Конвертация долларов в фунты")
    void testUSDToGBP() {
        assertEquals(78.0,
                converter.convert("USD", "GBP", 100.0), 0.01);
        assertEquals(39.0,
                converter.convert("USD", "GBP", 50.0), 0.01);
    }

    @Test
    @DisplayName("Конвертация долларов в иены")
    void testUSDToJPY() {
        assertEquals(14850.0,
                converter.convert("USD", "JPY", 100.0), 0.01);
        assertEquals(7425.0,
                converter.convert("USD", "JPY", 50.0), 0.01);
    }

    @Test
    @DisplayName("Конвертация между не-долларовыми валютами")
    void testEURToJPY() {
        assertEquals(16141.30,
                converter.convert("EUR", "JPY", 100.0), 0.01);
        assertEquals(8070.65,
                converter.convert("EUR", "JPY", 50.0), 0.01);
    }

    @Test
    @DisplayName("Проверка получения курса")
    void testGetRate() {
        assertEquals(1.0, converter.getRate("USD"), 0.001);
        assertEquals(0.92, converter.getRate("EUR"), 0.001);
        assertEquals(0.78, converter.getRate("GBP"), 0.001);
        assertEquals(148.5, converter.getRate("JPY"), 0.001);
    }

    @Test
    @DisplayName("Проверка исключений для неизвестных валют")
    void testUnknownCurrency() {
        assertThrows(IllegalArgumentException.class,
                () -> converter.convert("USD", "RUB", 100));
        assertThrows(IllegalArgumentException.class,
                () -> converter.convert("XYZ", "EUR", 100));
        assertThrows(IllegalArgumentException.class,
                () -> converter.getRate("RUB"));
    }

    @Test
    @DisplayName("Проверка отрицательной суммы")
    void testNegativeAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> converter.convert("USD", "EUR", -50));
    }

    @Test
    @DisplayName("Проверка нулевой суммы")
    void testZeroAmount() {
        assertEquals(0.0,
                converter.convert("USD", "EUR", 0.0), 0.001);
    }
}

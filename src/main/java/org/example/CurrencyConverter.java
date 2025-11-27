package org.example;

import java.util.HashMap;
import java.util.Map;

public class CurrencyConverter {

    private static final Map<String, Double> exchangeRates = new HashMap<>();

    static {
        exchangeRates.put("USD", 1.0);           // Доллар
        exchangeRates.put("EUR", 0.92);          // Евро
        exchangeRates.put("GBP", 0.78);          // Фунт стерлингов
        exchangeRates.put("JPY", 148.5);         // Иена
    }

    public double convert(String fromCurrency, String toCurrency, double amount) {
        if (!exchangeRates.containsKey(fromCurrency)) {
            throw new IllegalArgumentException("Неизвестная валюта: " + fromCurrency);
        }
        if (!exchangeRates.containsKey(toCurrency)) {
            throw new IllegalArgumentException("Неизвестная валюта: " + toCurrency);
        }
        if (amount < 0) {
            throw new IllegalArgumentException("Сумма не может быть отрицательной");
        }

        double fromRate = exchangeRates.get(fromCurrency);
        double toRate = exchangeRates.get(toCurrency);

        //  сумма * (курс целевой валюты / курс исходной валюты)
        return amount * (toRate / fromRate);
    }

    // Метод для получения курса валюты относительно USD
    public double getRate(String currency) {
        if (!exchangeRates.containsKey(currency)) {
            throw new IllegalArgumentException("Неизвестная валюта: " + currency);
        }
        return exchangeRates.get(currency);
    }
}
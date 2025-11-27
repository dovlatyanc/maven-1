package org.example;

public class GeometryCalculator {

    public double calculateTriangleArea(double base, double height) {
        if (base <= 0 || height <= 0) {
            throw new IllegalArgumentException("Основание и высота должны быть положительными");
        }
        return 0.5 * base * height;
    }


    public double calculateRectangleArea(double width, double height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Ширина и высота должны быть положительными");
        }
        return width * height;
    }

    public double calculateSquareArea(double side) {
        if (side <= 0) {
            throw new IllegalArgumentException("Сторона должна быть положительной");
        }
        return side * side;
    }

    public double calculateRhombusArea(double diagonal1, double diagonal2) {
        if (diagonal1 <= 0 || diagonal2 <= 0) {
            throw new IllegalArgumentException("Диагонали должны быть положительными");
        }
        return 0.5 * diagonal1 * diagonal2;
    }
}

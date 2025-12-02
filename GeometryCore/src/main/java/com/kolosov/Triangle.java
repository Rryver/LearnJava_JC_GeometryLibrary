package com.kolosov;

public class Triangle extends Geometry {
    private final double sideMain;
    private final double side2;
    private final double side3;

    public Triangle(double sideMain, double side2, double side3) {
        this.sideMain = sideMain;
        this.side2 = side2;
        this.side3 = side3;
    }

    @Override
    public double square() {
        return (sideMain * height()) / 2;
    }

    @Override
    public double perimeter() {
        return sideMain + side2 + side3;
    }

    private double height() {
        double p = perimeter() / 2;

        double tmp = p * (p - sideMain) * (p - side2) * (p - side3);
        return (2 * Math.sqrt(tmp)) / sideMain;
    }
}

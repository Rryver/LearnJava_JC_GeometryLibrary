package com.kolosov;

public class Sphere extends AbstractThreeDimensionalGeometry {
    private final double radius;

    public Sphere(double radius) {
        this.radius = radius;
    }

    @Override
    public double square() {
        return 4 * Math.PI * (radius * radius);
    }

    @Override
    public double perimeter() {
        throw new RuntimeException("Method Not Supported");
    }

    @Override
    public double volume() {
        return Math.PI * (radius * radius * radius) * ((double) 4 / 3);
    }
}

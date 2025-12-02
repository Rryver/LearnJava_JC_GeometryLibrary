package com.kolosov;

public class Cube extends AbstractThreeDimensionalGeometry {
    private final double side;

    public Cube(double side) {
        this.side = side;
    }

    @Override
    public double square() {
        return 6 * (side * side);
    }

    @Override
    public double perimeter() {
        return side * 12;
    }

    @Override
    public double volume() {
        return side * side * side;
    }

    public double getSide() {
        return side;
    }
}

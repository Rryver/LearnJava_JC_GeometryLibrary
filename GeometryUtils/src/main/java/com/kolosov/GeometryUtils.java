package com.kolosov;

public class GeometryUtils {

    public static <T extends Geometry> T findBigger(T o1, T o2) {
        return o1.square() > o2.square() ? o1 : o2;
    }

    public static <T extends Geometry> String perimeterAsString(T obj) {
        return String.valueOf(obj.perimeter());
    }
}

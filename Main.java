package com.generalassembly.oop;

import java.util.Objects;

public class Main {

    private static String getCircumferenceAndArea(Shape shape){
    return shape.getClass().getSimpleName()+" circumference,area=" + shape.getCircumference()+","+shape.getArea();
    }

    public static void main(String[] args) {
        System.out.println(getCircumferenceAndArea(new Triangle(3,4,5)));
        System.out.println(getCircumferenceAndArea(new Rectangle(4,5)));
        System.out.println(getCircumferenceAndArea(new Square(4)));
    }
}

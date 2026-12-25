package com.pkg.utils;

import com.pkg.geometry.Circle;
import com.pkg.geometry.Rectangle;

public class Calculate {

    static void main(String[] args) {
        Circle circle = new Circle(5.5);
        Rectangle rectangle = new Rectangle(23.5, 15);

        double areaCircle = Math.PI * Math.pow(circle.radius, 2);
        double areaRectangle = rectangle.length * rectangle.width;

        System.out.printf("Circle Area = %f \nRectangle Area = %f", areaCircle, areaRectangle);
    }
}

package com.cocubo.javacore.sealed_class;

import lombok.Getter;

@Getter
public final class Circle extends Shape {

    private final double radius;

    public Circle(double radius) {
        this.radius = radius;
    }
    /*
    karena ini adalah class final maka class ini tidak dapat di-extend oleh class manapun
     */
}

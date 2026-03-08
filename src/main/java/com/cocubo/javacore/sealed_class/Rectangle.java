package com.cocubo.javacore.sealed_class;

import lombok.Getter;

@Getter
public sealed class Rectangle extends Shape permits Square {
    private final double length;
    private final double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    /*
    karena class ini adalah sealed,maka class yang dapar extends class ini adalah
    semua class yang terlah di-permit
     */
}

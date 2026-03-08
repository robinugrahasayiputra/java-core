package com.cocubo.javacore.sealed_class;

public non-sealed class Square extends Rectangle {
    public Square(double side) {
        super(side, side);
    }

    /*
    karena ini adalah class non sealed maka class ini
    dapat di-extend oleh class lain tanpa batasan
     */
}

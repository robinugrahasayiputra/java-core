package com.cocubo.javacore.patttern_matching;

public class PatternMatching {

    record Point(int i, int j){}

    public static void main(String[] args){
        Object data = "contoh data";

        /*
        data diperiksa dan langsung ditampung menjadi sebuah variable tanpa melakukan
        casting manual
         */
        if(data instanceof String dataString){
            System.out.println(dataString.length());
        }

        switch (data) {
            case String s -> System.out.println("it's a string " + s);
            case Integer i -> System.out.println("it's an integer " + i.toString());
            default -> System.out.println("not match");
        }

        Object obj = new Point(10,20);
        /*
        dengan menggunakan pattern matching ini, parameter pada record dapat langsung
        digunakan tanpa inisiasi
         */
        if(obj instanceof Point(int i, int j) ){
            System.out.println(i+j);
        }

        switch (obj){
            case Point(int i, int j) when i>10 && j<100 -> System.out.println(j-i);
            case Point(int i, int j) -> System.out.println(i+j);
            default -> System.out.println("not a point");
        }
    }
}

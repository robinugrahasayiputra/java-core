package com.cocubo.javacore.stack_heap;

public class Stack {

    //code ini akan menyebabkan StackOverflowError karena infinite recursion
    private static void recursion(){
        recursion();
    }

    public static void main(String[] args) {
        recursion();
    }
}

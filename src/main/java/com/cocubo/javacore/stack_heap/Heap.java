package com.cocubo.javacore.stack_heap;

import org.springframework.validation.ObjectError;

import java.util.ArrayList;
import java.util.List;

public class Heap {

    //ini akan menyebabkan outofmemory error
    public static void main(String[] args) {
        List<Object> data = new ArrayList<>();
        while(true){
            data.add(new Object());
        }
    }
}

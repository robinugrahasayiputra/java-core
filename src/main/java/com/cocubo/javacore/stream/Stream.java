package com.cocubo.javacore.stream;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Stream {

    @Data
    @AllArgsConstructor
    static class UserDto{
        int id;
        String name;
        boolean active;
    }

    public static void main(String[] args) {
        List<Integer> numbers = List.of(1,2,3,4,5,6,7,8,9);
        List<String> users = List.of("robb", "john", "brand", "arya-cucubo");

        //stream digunakan untuk filter data
        List<Integer> evenNumbers = numbers.stream().filter(num -> num%2 == 0).toList();

        //stream figunakan untuk transformasi data
        List<String> upUsers = users.stream().map(String::toUpperCase).toList();

        //stream digunakan untuk aggragation
        int sumNumbers = numbers.stream().mapToInt(Integer::intValue).sum();

        //stream digunakan untuk grouping data
        Map<Integer, List<Integer>> groupedNumbers = numbers.stream()
                .collect(Collectors.groupingBy(num-> num%3));
        System.out.println(groupedNumbers);

        List<UserDto> userDtos = new ArrayList<>();
        userDtos.add(new UserDto(1,"robb", true));
        userDtos.add(new UserDto(2,"john", true));
        userDtos.add(new UserDto(1,"arya", true));
        userDtos.add(new UserDto(1,"brand", true));
        userDtos.add(new UserDto(1,"rickon", false));

        List<String> inactiveUser = userDtos.stream()
                .filter(userDto -> !userDto.active)
                .map(UserDto::getName)
                .toList();
        System.out.println(inactiveUser);
    }
}

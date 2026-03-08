package com.cocubo.javacore.virtual_threads;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

public class BatchProcessing {
    record User(int id, String name){}

    private static void processUser(User user){
        System.out.println(user.name);
    }

    public static void main(String[] args) {
        List<User> users = new ArrayList<>();
        users.add(new User(1, "robb"));
        users.add(new User(2, "jon"));

        try(var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            users.forEach(user -> executor.submit(() -> processUser(user)));
        }
    }
}

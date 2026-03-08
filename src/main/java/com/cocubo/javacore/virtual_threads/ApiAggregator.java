package com.cocubo.javacore.virtual_threads;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ApiAggregator {

    record User(int id, String name){}
    record Order(int id, int quantity){}
    record Payment(int id, Double price){}
    record Dashboard(User user, List<Order> orders, Payment payment){}

    private User getUser(){
        return new User(1, "rob");
    }

    private List<Order> getOrder(){
        List<Order> res = new ArrayList<>();
        res.add(new Order(1, 100));
        res.add(new Order(2, 200));
        return res;
    }

    private Payment getPayment(){
        return new Payment(1, 500000d);
    }

    public Dashboard getDashboard() throws ExecutionException, InterruptedException {

        //semua call akan berjalan dalam virtual thread
        try(var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            Future<User> user = executor.submit(this::getUser);
            Future<List<Order>> orders = executor.submit(this::getOrder);
            Future<Payment> payment = executor.submit(this::getPayment);

            return new Dashboard(user.get(), orders.get(), payment.get());
        }
    }


}

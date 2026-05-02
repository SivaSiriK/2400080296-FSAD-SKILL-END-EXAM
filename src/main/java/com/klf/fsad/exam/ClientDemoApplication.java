package com.klf.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Date;

@SpringBootApplication
public class ClientDemoApplication implements CommandLineRunner {

    @Autowired
    private DeliveryRepository repo;

    public static void main(String[] args) {
        SpringApplication.run(ClientDemoApplication.class, args);
    }

    @Override
    public void run(String... args) {

        // INSERT
        Delivery d = new Delivery(
                "Amazon Order",
                new Date(),
                "Delivered",
                "Hyderabad",
                1000
        );

        repo.save(d);
        System.out.println("Inserted Successfully!");

        // DELETE using HQL positional parameter
        int result = repo.deleteByIdHQL(d.getId());
        System.out.println("Deleted Records: " + result);
    }
}
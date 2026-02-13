package com.example.lab1.demo;

import com.example.lab1.demo.car.Car;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Chạy ngay sau khi Spring Boot start
 * Dùng để test Spring Core (KHÔNG cần Web)
 */
@Component
public class TestRunner implements CommandLineRunner {

    private final Car car;

    public TestRunner(Car car) {
        this.car = car;
    }

    @Override
    public void run(String... args) {
        car.drive();
    }
}
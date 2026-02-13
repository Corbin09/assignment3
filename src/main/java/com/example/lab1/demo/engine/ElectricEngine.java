package com.example.lab1.demo.engine;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

/**
 * Implementation 2 của Engine
 * Không dùng @Primary → không được chọn mặc định
 */
@Component
@Primary
public class ElectricEngine implements Engine {

    @Override
    public String start() {
        return "Electric Engine started silently!";
    }
}
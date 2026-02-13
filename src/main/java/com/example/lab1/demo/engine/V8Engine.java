package com.example.lab1.demo.engine;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

/**
 * Implementation 1 của Engine
 * @Component: đăng ký Bean với Spring IoC Container
 * @Primary: ưu tiên inject nếu có nhiều implementation
 */
@Component
public class V8Engine implements Engine {

    @Override
    public String start() {
        return "V8 Engine started with loud roar!";
    }
}

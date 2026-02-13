package com.example.lab1.demo.car;

import com.example.lab1.demo.engine.Engine;
import org.springframework.stereotype.Component;

/**
 * Car phụ thuộc vào Engine
 * - Không new Engine()
 * - Spring inject Engine thông qua constructor
 */
@Component
public class Car {

    private final Engine engine;

    /**
     * Constructor Injection (BEST PRACTICE)
     * Spring sẽ:
     * 1. Tìm Bean kiểu Engine
     * 2. Inject vào constructor
     */
    public Car(Engine engine) {
        this.engine = engine;
    }

    public void drive() {
        System.out.println(engine.start());
    }
}

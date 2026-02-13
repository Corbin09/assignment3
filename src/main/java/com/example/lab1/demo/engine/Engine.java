package com.example.lab1.demo.engine;

/**
 * Interface Engine
 * - Car sẽ phụ thuộc vào interface này
 * - KHÔNG phụ thuộc vào class cụ thể (Loose Coupling)
 */
public interface Engine {

    /**
     * start()
     * @return mô tả trạng thái khởi động của động cơ
     */
    String start();
}


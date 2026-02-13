package com.example.lab1.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Class khởi động Spring Boot
 * - @SpringBootApplication = @Configuration + @EnableAutoConfiguration + @ComponentScan
 * - ComponentScan sẽ quét tất cả package con của com.example.lab1
 */
@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}
}


package com.example.awsdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AwsDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(AwsDemoApplication.class, args);
        System.out.println("=================================================");
        System.out.println("✅ Aplicación iniciada correctamente");
        System.out.println("🌐 Accede a: http://localhost:8080");
        System.out.println("=================================================");
    }
}

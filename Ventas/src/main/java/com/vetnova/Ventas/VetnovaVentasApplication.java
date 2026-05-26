package com.vetnova.Ventas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class VetnovaVentasApplication {
    public static void main(String[] args) {
        SpringApplication.run(VetnovaVentasApplication.class, args);
    }
}

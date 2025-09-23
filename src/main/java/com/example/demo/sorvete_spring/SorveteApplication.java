package com.example.demo.sorvete_spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SorveteApplication {
    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(SorveteApplication.class, args);
        IceCreamMachine machine = context.getBean(IceCreamMachine.class);
        machine.serve();
    }
}

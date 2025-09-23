package com.example.demo.sorvete_spring;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class ChocolateIceCream implements IceCream {
    @Override
    public String getFlavor() {
        return "Chocolate";
    }
}

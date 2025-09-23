package com.example.demo.sorvete_spring;

import org.springframework.stereotype.Component;

@Component
public class VanillaIceCream implements IceCream{

    @Override
    public String getFlavor() {
        return "Vanilla";
    }
}

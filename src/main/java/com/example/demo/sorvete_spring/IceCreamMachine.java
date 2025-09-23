package com.example.demo.sorvete_spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class IceCreamMachine {
    private IceCream iceCream;

    @Autowired
    public IceCreamMachine(IceCream iceCream) {
        this.iceCream = iceCream;
    }

    public void serve() {
        System.out.println("Sorvete servido: " + iceCream.getFlavor());
    }
}

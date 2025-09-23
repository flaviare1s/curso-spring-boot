package com.example.demo.sorvete;

public class IceCreamMachine {
    private final IceCream iceCream;

    public IceCreamMachine(IceCream iceCream) {
        this.iceCream = iceCream;
    }

    public void serve() {
        System.out.println("Sorvete servido: " + iceCream.getFlavor());
    }
}

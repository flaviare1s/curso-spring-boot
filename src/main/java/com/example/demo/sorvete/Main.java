package com.example.demo.sorvete;

public class Main {
    public static void main(String[] args) {
        IceCream iceCream = new VanillaIceCream();
        IceCreamMachine machine = new IceCreamMachine(iceCream);
        machine.serve();
    }
}

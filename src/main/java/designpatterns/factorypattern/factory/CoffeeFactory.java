package designpatterns.factorypattern.factory;

import java.util.Stack;

public class CoffeeFactory implements AbstractCoffeeFactory {
    @Override
    public Coffee getCoffee(String coffeeType) {
        final Coffee coffee;

        if(coffeeType.equals("Capuccino")) {
            coffee = new Capuccino();
        } else if(coffeeType.equals("Espresso")) {
            coffee = new Espresso();
        } else {
            coffee = new Robusta();
        }

        return coffee;
    }
}
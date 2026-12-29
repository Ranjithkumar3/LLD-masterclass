package designpatterns.factorypattern.abstractfactory;

import designpatterns.factorypattern.abstractfactory.coffee.Coffee;
import designpatterns.factorypattern.abstractfactory.factory.CoffeeFactory;

public class Tester {
    public static void main(String[] args) {
        CoffeeServer coffeeServer = new CoffeeServer(new CoffeeFactory());
        Coffee coffee = coffeeServer.serveCoffee("espresso");
        System.out.println(coffee);
    }
}

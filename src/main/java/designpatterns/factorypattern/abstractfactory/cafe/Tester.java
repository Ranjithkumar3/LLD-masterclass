package designpatterns.factorypattern.abstractfactory.cafe;

import designpatterns.factorypattern.abstractfactory.cafe.coffee.Coffee;
import designpatterns.factorypattern.abstractfactory.cafe.factory.CoffeeFactory;

public class Tester {
    public static void main(String[] args) {
        CoffeeServer coffeeServer = new CoffeeServer(new CoffeeFactory());
        Coffee coffee = coffeeServer.serveCoffee("espresso");
        System.out.println(coffee);
    }
}

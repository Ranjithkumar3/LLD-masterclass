package designpatterns.factorypattern.withoutfactory;

public class Tester {
    public static void main(String[] args) {
        CoffeeServer coffeeServer = new CoffeeServer();
        Coffee coffee = coffeeServer.serveCoffee("espresso");
        System.out.println(coffee);
    }
}

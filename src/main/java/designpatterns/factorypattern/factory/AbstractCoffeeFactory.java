package designpatterns.factorypattern.factory;

public interface AbstractCoffeeFactory {
    Coffee getCoffee(String coffeeType);
}

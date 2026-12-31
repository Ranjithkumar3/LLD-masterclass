package designpatterns.factorypattern.factory.cafe;

public interface AbstractCoffeeFactory {
    Coffee getCoffee(String coffeeType);
}

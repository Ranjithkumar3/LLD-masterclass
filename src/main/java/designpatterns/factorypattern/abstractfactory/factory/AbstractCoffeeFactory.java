package designpatterns.factorypattern.abstractfactory.factory;

import designpatterns.factorypattern.abstractfactory.coffee.Coffee;

public interface AbstractCoffeeFactory {
    Coffee getCoffee(String coffeeType);
}

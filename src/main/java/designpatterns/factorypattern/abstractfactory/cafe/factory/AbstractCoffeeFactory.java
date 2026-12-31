package designpatterns.factorypattern.abstractfactory.cafe.factory;

import designpatterns.factorypattern.abstractfactory.cafe.coffee.Coffee;

public interface AbstractCoffeeFactory {
    Coffee getCoffee(String coffeeType);
}

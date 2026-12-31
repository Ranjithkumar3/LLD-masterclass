package designpatterns.factorypattern.abstractfactory.cafe;

import designpatterns.factorypattern.abstractfactory.cafe.coffee.Coffee;
import designpatterns.factorypattern.abstractfactory.cafe.factory.AbstractCoffeeFactory;

public class CoffeeServer {
    public final AbstractCoffeeFactory factory;

    public CoffeeServer(AbstractCoffeeFactory factory) {
        this.factory = factory;
    }

    public Coffee serveCoffee(String coffeeType) {
        Coffee coffee = factory.getCoffee(coffeeType);
        coffee.brew();
        coffee.boil();

        return coffee;
    }
}

//After introduction of Factory class, This class is dependent only on abstract coffee and abstract coffeefactory .
//We got rid of concrete types like the concrete coffee types
package designpatterns.factorypattern.abstractfactory.factory;

import designpatterns.factorypattern.abstractfactory.coffee.Capuccino;
import designpatterns.factorypattern.abstractfactory.coffee.Coffee;
import designpatterns.factorypattern.abstractfactory.coffee.Espresso;
import designpatterns.factorypattern.abstractfactory.coffee.Robusta;

public class CoffeeFactory implements AbstractCoffeeFactory {
    @Override
    public Coffee getCoffee(String coffeeType) {
        final Coffee coffee;

        if(coffeeType.equals("Capuccino")) {
            coffee = new Capuccino(new CapuccinoIngredientFactory());
        } else if(coffeeType.equals("Espresso")) {
            coffee = new Espresso(new EspressoIngredientFactory());
        } else {
            coffee = new Robusta(new RobustaIngredientFactory());
        }

        return coffee;
    }
}
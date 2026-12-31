package designpatterns.factorypattern.abstractfactory.cafe.coffee;

import designpatterns.factorypattern.abstractfactory.cafe.factory.IngredientFactory;

public class Espresso extends Coffee {
    public Espresso(IngredientFactory ingredientFactory) {
        super(ingredientFactory);
    }

    @Override
    public void brew() {

    }

    @Override
    public void boil() {

    }
}

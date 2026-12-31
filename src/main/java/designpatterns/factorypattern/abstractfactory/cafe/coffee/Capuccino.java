package designpatterns.factorypattern.abstractfactory.cafe.coffee;

import designpatterns.factorypattern.abstractfactory.cafe.factory.IngredientFactory;

public class Capuccino extends Coffee {
    public Capuccino(IngredientFactory ingredientFactory) {
        super(ingredientFactory);
    }

    @Override
    public void brew() {

    }

    @Override
    public void boil() {

    }
}

package designpatterns.factorypattern.abstractfactory.cafe.coffee;

import designpatterns.factorypattern.abstractfactory.cafe.factory.IngredientFactory;

public class Robusta extends Coffee {
    public Robusta(IngredientFactory ingredientFactory) {
        super(ingredientFactory);
    }

    @Override
    public void brew() {

    }

    @Override
    public void boil() {

    }
}

package designpatterns.factorypattern.abstractfactory.cafe.coffee;

import designpatterns.factorypattern.abstractfactory.cafe.factory.IngredientFactory;

public abstract class Coffee {
    private final IngredientFactory ingredientFactory;

    protected Coffee(IngredientFactory ingredientFactory) {
        this.ingredientFactory = ingredientFactory;
    }

    public abstract void brew();
    public abstract void boil();
}

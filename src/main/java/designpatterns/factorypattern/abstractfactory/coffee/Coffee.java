package designpatterns.factorypattern.abstractfactory.coffee;

import designpatterns.factorypattern.abstractfactory.factory.IngredientFactory;
import designpatterns.factorypattern.abstractfactory.sugar.Sugar;
import designpatterns.factorypattern.abstractfactory.bean.Bean;
import designpatterns.factorypattern.abstractfactory.milk.Milk;

public abstract class Coffee {
    private final IngredientFactory ingredientFactory;

    protected Coffee(IngredientFactory ingredientFactory) {
        this.ingredientFactory = ingredientFactory;
    }

    public abstract void brew();
    public abstract void boil();
}

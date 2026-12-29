package designpatterns.factorypattern.abstractfactory.coffee;

import designpatterns.factorypattern.abstractfactory.factory.IngredientFactory;
import designpatterns.factorypattern.abstractfactory.sugar.Sugar;
import designpatterns.factorypattern.abstractfactory.bean.Bean;
import designpatterns.factorypattern.abstractfactory.milk.Milk;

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

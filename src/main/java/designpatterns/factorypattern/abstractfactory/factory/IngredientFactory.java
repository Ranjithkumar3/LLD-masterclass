package designpatterns.factorypattern.abstractfactory.factory;

import designpatterns.factorypattern.abstractfactory.bean.Bean;
import designpatterns.factorypattern.abstractfactory.milk.Milk;
import designpatterns.factorypattern.abstractfactory.sugar.Sugar;

public interface IngredientFactory {
    Bean getBean();
    Sugar getSugar();
    Milk getMilk();
}
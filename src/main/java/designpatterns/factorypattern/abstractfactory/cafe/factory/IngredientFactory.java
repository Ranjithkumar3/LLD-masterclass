package designpatterns.factorypattern.abstractfactory.cafe.factory;

import designpatterns.factorypattern.abstractfactory.cafe.bean.Bean;
import designpatterns.factorypattern.abstractfactory.cafe.milk.Milk;
import designpatterns.factorypattern.abstractfactory.cafe.sugar.Sugar;

public interface IngredientFactory {
    Bean getBean();
    Sugar getSugar();
    Milk getMilk();
}
package designpatterns.factorypattern.abstractfactory.factory;

import designpatterns.factorypattern.abstractfactory.bean.AmericanBean;
import designpatterns.factorypattern.abstractfactory.bean.Bean;
import designpatterns.factorypattern.abstractfactory.milk.Milk;
import designpatterns.factorypattern.abstractfactory.milk.PowderedMilk;
import designpatterns.factorypattern.abstractfactory.sugar.RegularSugar;
import designpatterns.factorypattern.abstractfactory.sugar.Sugar;

public class RobustaIngredientFactory implements IngredientFactory {
    @Override
    public Bean getBean() {
        return new AmericanBean();
    }

    @Override
    public Sugar getSugar() {
        return new RegularSugar();
    }

    @Override
    public Milk getMilk() {
        return new PowderedMilk();
    }
}

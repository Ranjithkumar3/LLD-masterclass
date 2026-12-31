package designpatterns.factorypattern.abstractfactory.cafe.factory;

import designpatterns.factorypattern.abstractfactory.cafe.bean.AmericanBean;
import designpatterns.factorypattern.abstractfactory.cafe.bean.Bean;
import designpatterns.factorypattern.abstractfactory.cafe.milk.Milk;
import designpatterns.factorypattern.abstractfactory.cafe.milk.PowderedMilk;
import designpatterns.factorypattern.abstractfactory.cafe.sugar.RegularSugar;
import designpatterns.factorypattern.abstractfactory.cafe.sugar.Sugar;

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

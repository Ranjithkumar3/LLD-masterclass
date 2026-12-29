package designpatterns.factorypattern.abstractfactory.factory;

import designpatterns.factorypattern.abstractfactory.bean.AmericanBean;
import designpatterns.factorypattern.abstractfactory.bean.Bean;
import designpatterns.factorypattern.abstractfactory.milk.CowMilk;
import designpatterns.factorypattern.abstractfactory.milk.Milk;
import designpatterns.factorypattern.abstractfactory.sugar.BrownSugar;
import designpatterns.factorypattern.abstractfactory.sugar.Sugar;

public class CapuccinoIngredientFactory implements IngredientFactory {
    @Override
    public Bean getBean() {
        return new AmericanBean();
    }

    @Override
    public Sugar getSugar() {
        return new BrownSugar();
    }

    @Override
    public Milk getMilk() {
        return new CowMilk();
    }
}

package designpatterns.factorypattern.abstractfactory.factory;

import designpatterns.factorypattern.abstractfactory.bean.Bean;
import designpatterns.factorypattern.abstractfactory.bean.FrenchBean;
import designpatterns.factorypattern.abstractfactory.milk.CowMilk;
import designpatterns.factorypattern.abstractfactory.milk.Milk;
import designpatterns.factorypattern.abstractfactory.sugar.BrownSugar;
import designpatterns.factorypattern.abstractfactory.sugar.Sugar;

public class EspressoIngredientFactory implements IngredientFactory {
    @Override
    public Bean getBean() {
        return new FrenchBean();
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

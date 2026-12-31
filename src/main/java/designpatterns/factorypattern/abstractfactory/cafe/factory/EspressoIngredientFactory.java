package designpatterns.factorypattern.abstractfactory.cafe.factory;

import designpatterns.factorypattern.abstractfactory.cafe.bean.Bean;
import designpatterns.factorypattern.abstractfactory.cafe.bean.FrenchBean;
import designpatterns.factorypattern.abstractfactory.cafe.milk.CowMilk;
import designpatterns.factorypattern.abstractfactory.cafe.milk.Milk;
import designpatterns.factorypattern.abstractfactory.cafe.sugar.BrownSugar;
import designpatterns.factorypattern.abstractfactory.cafe.sugar.Sugar;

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

package designpatterns.factorypattern.abstractfactory.restaurant.factory;

import designpatterns.factorypattern.abstractfactory.restaurant.dessert.Dessert;
import designpatterns.factorypattern.abstractfactory.restaurant.dessert.RegularDessert;
import designpatterns.factorypattern.abstractfactory.restaurant.drink.Drink;
import designpatterns.factorypattern.abstractfactory.restaurant.drink.RegularDrink;
import designpatterns.factorypattern.abstractfactory.restaurant.maindish.MainDish;
import designpatterns.factorypattern.abstractfactory.restaurant.maindish.RegularMainDish;

public class RegularMealFactory implements MealTypeFactory {

    @Override
    public MainDish getMainDish() {
        return new RegularMainDish();
    }

    @Override
    public Drink getDrink() {
        return new RegularDrink();
    }

    @Override
    public Dessert getDessert() {
        return new RegularDessert();
    }
}

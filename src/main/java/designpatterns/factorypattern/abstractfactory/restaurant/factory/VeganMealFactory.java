package designpatterns.factorypattern.abstractfactory.restaurant.factory;

import designpatterns.factorypattern.abstractfactory.restaurant.dessert.Dessert;
import designpatterns.factorypattern.abstractfactory.restaurant.dessert.VeganDessert;
import designpatterns.factorypattern.abstractfactory.restaurant.drink.Drink;
import designpatterns.factorypattern.abstractfactory.restaurant.drink.VeganDrink;
import designpatterns.factorypattern.abstractfactory.restaurant.maindish.MainDish;
import designpatterns.factorypattern.abstractfactory.restaurant.maindish.VeganMainDish;

public class VeganMealFactory implements MealTypeFactory {

    @Override
    public MainDish getMainDish() {
        return new VeganMainDish();
    }

    @Override
    public Drink getDrink() {
        return new VeganDrink();
    }

    @Override
    public Dessert getDessert() {
        return new VeganDessert();
    }
}

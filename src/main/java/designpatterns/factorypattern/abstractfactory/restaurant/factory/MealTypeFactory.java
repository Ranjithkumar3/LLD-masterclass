package designpatterns.factorypattern.abstractfactory.restaurant.factory;

import designpatterns.factorypattern.abstractfactory.restaurant.dessert.Dessert;
import designpatterns.factorypattern.abstractfactory.restaurant.drink.Drink;
import designpatterns.factorypattern.abstractfactory.restaurant.maindish.MainDish;

public interface MealTypeFactory {
    MainDish getMainDish();
    Drink getDrink();
    Dessert getDessert();
}

package designpatterns.factorypattern.abstractfactory.restaurant.factory;

import designpatterns.factorypattern.abstractfactory.restaurant.meal.Meal;

public interface AbstractMealFactory {
    Meal getMeal(String mealOption);
}

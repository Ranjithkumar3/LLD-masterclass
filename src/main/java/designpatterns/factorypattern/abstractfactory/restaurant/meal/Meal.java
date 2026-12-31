package designpatterns.factorypattern.abstractfactory.restaurant.meal;

import designpatterns.factorypattern.abstractfactory.restaurant.dessert.Dessert;
import designpatterns.factorypattern.abstractfactory.restaurant.drink.Drink;
import designpatterns.factorypattern.abstractfactory.restaurant.factory.MealFactory;
import designpatterns.factorypattern.abstractfactory.restaurant.factory.MealTypeFactory;
import designpatterns.factorypattern.abstractfactory.restaurant.maindish.MainDish;

public abstract class Meal {
    private final MealTypeFactory mealTypeFactory;

    public Meal(MealTypeFactory mealTypeFactory) {
        this.mealTypeFactory = mealTypeFactory;
    }

    public abstract void prepareMeal();

    public abstract void deliverMeal();
}

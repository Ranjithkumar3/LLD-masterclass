package designpatterns.factorypattern.abstractfactory.restaurant.meal;

import designpatterns.factorypattern.abstractfactory.restaurant.dessert.Dessert;
import designpatterns.factorypattern.abstractfactory.restaurant.drink.Drink;
import designpatterns.factorypattern.abstractfactory.restaurant.factory.MealFactory;
import designpatterns.factorypattern.abstractfactory.restaurant.factory.MealTypeFactory;
import designpatterns.factorypattern.abstractfactory.restaurant.maindish.MainDish;

public class RegularMeal extends Meal {
    public RegularMeal(MealTypeFactory mealTypeFactory) {
        super(mealTypeFactory);
    }

    @Override
    public void prepareMeal() {
        System.out.println("Preparing regular meal");
    }

    @Override
    public void deliverMeal() {
        System.out.println("Deliver regular meal");
    }
}

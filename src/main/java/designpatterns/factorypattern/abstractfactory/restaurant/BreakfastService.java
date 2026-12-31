package designpatterns.factorypattern.abstractfactory.restaurant;

import designpatterns.factorypattern.abstractfactory.restaurant.factory.MealFactory;
import designpatterns.factorypattern.abstractfactory.restaurant.meal.Meal;

public class BreakfastService {
    private final MealFactory mealFactory;

    public BreakfastService(MealFactory mealFactory) {
        this.mealFactory = mealFactory;
    }

    public Meal getBreakFast(String mealOption) {
        Meal meal = mealFactory.getMeal(mealOption);
        meal.prepareMeal();
        meal.deliverMeal();
        return meal;
    }
}

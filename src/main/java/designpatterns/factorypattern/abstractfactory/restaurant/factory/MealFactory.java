package designpatterns.factorypattern.abstractfactory.restaurant.factory;

import designpatterns.factorypattern.abstractfactory.restaurant.meal.Meal;
import designpatterns.factorypattern.abstractfactory.restaurant.meal.RegularMeal;
import designpatterns.factorypattern.abstractfactory.restaurant.meal.VeganMeal;

public class MealFactory implements AbstractMealFactory {
    @Override
    public Meal getMeal(String mealOption) {
        final Meal meal;

        if("VEGAN".equalsIgnoreCase(mealOption)) {
            meal = new VeganMeal(new VeganMealFactory());
        } else {
            meal = new RegularMeal(new RegularMealFactory());
        }

        return meal;
    }
}

package designpatterns.factorypattern.abstractfactory.restaurant;

import designpatterns.factorypattern.abstractfactory.restaurant.factory.MealFactory;
import designpatterns.factorypattern.abstractfactory.restaurant.meal.Meal;

public class RestaurantClient {
    public static void main(String[] args) {
        BreakfastService breakfastService = new BreakfastService(new MealFactory());
        Meal breakfast = breakfastService.getBreakFast("Regular");
        System.out.println(breakfast);
    }
}

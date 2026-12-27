package designpatterns.factorypattern.withoutfactory;

public class CoffeeServer {
    public Coffee serveCoffee(String coffeeType) {
        final Coffee coffee;

        if(coffeeType.equals("Capuccino")) {
            coffee = new Capuccino();
        } else if(coffeeType.equals("Espresso")) {
            coffee = new Espresso();
        } else {
            coffee = new Robusta();
        }

        coffee.brew();
        coffee.boil();

        return coffee;
    }
}

//Violates DIP - Coding towards concrete classes - new Capuccino(), new Espresso(), etc.
//Violates OCP - If a new coffee type gets created, we need to add a new if condition.

//To solve this issue, we need to delegate the creation responsibility to a newer class which is called as Factory pattern.
//Depedency tree without factory

//CoffeeServer class depends on abstract Coffee class as well as concrete Espresso and Robusta classes.

package forelesning.uke12.javafx.pizza.model.listeners;

import forelesning.uke12.javafx.pizza.model.Pizza;
import forelesning.uke12.javafx.pizza.model.PizzaStore;

public interface IPizzaListener {
    void pizzaAdded(PizzaStore store, Pizza pizza);
    void pizzaRemoved(PizzaStore store, Pizza pizza);
}

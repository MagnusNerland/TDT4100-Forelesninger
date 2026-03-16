package forelesning.uke12.javafx.pizza.model;

import forelesning.uke12.javafx.pizza.model.toppingdecorators.ITopping;

public abstract class ToppingDecorator implements Pizza {
    protected Pizza pizza;

    public ToppingDecorator(Pizza pizza) {
        this.pizza = pizza;
    }

    public String getDescription() {
        return pizza.getDescription();
    }

    public double getCost() {
        return pizza.getCost();
    }

    public Pizza addTopping(ITopping topping) {
        pizza = pizza.addTopping(topping);
        return this;
    }
}

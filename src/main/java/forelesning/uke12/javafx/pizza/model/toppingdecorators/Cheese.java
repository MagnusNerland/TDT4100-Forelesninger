package forelesning.uke12.javafx.pizza.model.toppingdecorators;

public class Cheese implements ITopping {
    private double cost;

    public Cheese(double cost) {
        this.cost = cost;
    }

    public String getName() {
        return "Cheese";
    }

    public double getCost() {
        return cost;
    }
}

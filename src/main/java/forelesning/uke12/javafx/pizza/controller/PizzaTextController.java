package forelesning.uke12.javafx.pizza.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import forelesning.uke12.javafx.pizza.model.PizzaStore;
import forelesning.uke12.javafx.pizza.model.*;
import forelesning.uke12.javafx.pizza.model.toppingdecorators.Cheese;
import forelesning.uke12.javafx.pizza.model.toppingdecorators.Ham;
import forelesning.uke12.javafx.pizza.model.toppingdecorators.ITopping;
import forelesning.uke12.javafx.pizza.model.toppingdecorators.Mushroom;
import forelesning.uke12.javafx.pizza.model.toppingdecorators.Olives;
import forelesning.uke12.javafx.pizza.model.toppingdecorators.Onions;
import forelesning.uke12.javafx.pizza.model.toppingdecorators.Pepperoni;
import forelesning.uke12.javafx.pizza.model.toppingdecorators.Pineapple;

public class PizzaTextController {
    private PizzaStore store;
    private Scanner scanner;

    public PizzaTextController(PizzaStore store) {
        this.store = store;
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        System.out.println("Welcome to PizzaStore! Here is the syntax for ordering a pizza:");
        System.out.println("  <customer name> <topping1> <topping2> ...");
        System.out.println("Available toppings:");
        List<ITopping> toppings = store.getToppingsList();
        for (ITopping topping : toppings) {
            System.out.println("  " + topping.getName());
        }
        System.out.println("What would you like to do?");

        while (true) {
            System.out.print("list, order name topping topping ..., pickup name: ");
            String input = scanner.nextLine();
            String[] parts = input.split(" ");
            String command = parts[0];

            if (command.equalsIgnoreCase("quit")) {
                break;
            } else if (command.equalsIgnoreCase("list")) {
                System.out.println(store);
            } else if (command.equalsIgnoreCase("pickup")) {
                String customerName = parts[1];
                double cost = store.collectPizzas(customerName);
                System.out.println(customerName + ", your order is ready! The total cost is " + cost + " kr.");
            } else {
                String customerName = command;
                String toppingsList = input.substring(command.length()).trim();
                store.addToOrder(customerName, toppingsList.replace(" ", ","));
                System.out.println("Added pizza to order for " + customerName + " with "+toppingsList+".");
            }
        }

        scanner.close();
    }

    /* Denne klassen virker tydeligvis ikke helt!
    Jeg skal få sett på det senere. Lover, assa.
    */
    public static void main(String[] args) {
        List<ITopping> availableToppings = new ArrayList<>();
        availableToppings.add(new Cheese(2.5));
        availableToppings.add(new Ham(3.0));
        availableToppings.add(new Mushroom(1.5));
        availableToppings.add(new Olives(1.5));
        availableToppings.add(new Onions(1.0));
        availableToppings.add(new Pepperoni(2.0));
        availableToppings.add(new Pineapple(2.0));
    
        // Create a PizzaStore instance
        PizzaStore pizzaStore = new PizzaStore(availableToppings);
        PizzaTextController controller = new PizzaTextController(pizzaStore);
        controller.run();
    }
}

package forelesning.uke12.javafx.car.terminal;

import java.util.Scanner;

import forelesning.uke12.javafx.car.model.Car;
import forelesning.uke12.javafx.car.model.Person;

public class TerminalCar {

    private Car car;
    private Scanner scanner;

    public TerminalCar() {
        scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        TerminalCar terminalCar = new TerminalCar();
        terminalCar.start();
    }

    public void start() {
        while (true) {
            displayMenu();
            int choice = getUserChoice();

            switch (choice) {
                case 1:
                    handleSetCar();
                    break;
                case 2:
                    handleSetDriver();
                    break;
                case 3:
                    handleAddPassenger();
                    break;
                case 4:
                    handleRemovePassenger();
                    break;
                case 5:
                    displayCarInfo();
                    break;
                case 6:
                    System.out.println("Avslutter programmet.");
                    return;
                default:
                    System.out.println("Ugyldig valg. Prøv igjen.");
            }
        }
    }

    private void displayMenu() {
        System.out.println("\n--- Bilterminal Meny ---");
        System.out.println("1. Sett bildetaljer");
        System.out.println("2. Sett sjåfør");
        System.out.println("3. Legg til passasjer");
        System.out.println("4. Fjern passasjer");
        System.out.println("5. Vis bilinformasjon");
        System.out.println("6. Avslutt");
        System.out.print("Velg et alternativ: ");
    }

    private int getUserChoice() {
        return Integer.parseInt(scanner.nextLine());
    }

    private void handleSetCar() {
        System.out.print("Skriv inn registreringsnummer: ");
        String regnr = scanner.nextLine();
        System.out.print("Skriv inn antall seter: ");
        int seats = Integer.parseInt(scanner.nextLine());

        try {
            car = new Car(regnr, seats);
            System.out.println("Bil klar: "+car);
        } catch (Exception e) {
            System.out.println("Feil ved oppsett av bil: " + e.getMessage());
        }
    }

    private void handleSetDriver() {
        if (car == null) {
            System.out.println("Du må sette opp bilen først.");
            return;
        }

        System.out.print("Skriv inn sjåførens navn: ");
        String name = scanner.nextLine();
        System.out.print("Skriv inn sjåførens alder: ");
        int age = Integer.parseInt(scanner.nextLine());

        car.setDriver(new Person(name, age));
        System.out.println("Sjåfør satt.");
    }

    private void handleAddPassenger() {
        if (car == null) {
            System.out.println("Du må sette opp bilen først.");
            return;
        }

        System.out.print("Skriv inn passasjerens navn: ");
        String name = scanner.nextLine();
        System.out.print("Skriv inn passasjerens alder: ");
        int age = Integer.parseInt(scanner.nextLine());

        if (!car.isFull()) {
            car.addPassenger(new Person(name, age));
            System.out.println("Passasjer lagt til.");
        } else {
            System.out.println("Bilen er full. Kan ikke legge til flere passasjerer.");
        }
    }

    private void handleRemovePassenger() {
        if (car == null) {
            System.out.println("Du må registrere en bil først.");
            return;
        }

        System.out.print("Skriv inn navnet på passasjeren som skal fjernes: ");
        String name = scanner.nextLine();

        if (car.removePassenger(name)) {
            System.out.println(name+" fjernet.");
        } else {
            System.out.println(name+" ikke funnet.");
        }
    }

    private void displayCarInfo() {
        if (car != null) {
            System.out.println("\nBilinformasjon:");
            System.out.println(car);
            System.out.println("Total alder på passasjerer: " + car.getTotalAge());
        } else {
            System.out.println("Bilen er ikke satt opp ennå.");
        }
    }
}

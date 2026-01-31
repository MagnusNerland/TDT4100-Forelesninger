package of.of3.lf;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SelfServiceCheckout {

    private static final List<String> DAYS = List.of("mon", "tue", "wed", "thu", "fri", "sat", "sun");
    private static final String PASSWORD_REGEX = "^(?=.*[0-9])(?=.*[a-zA-Z]).{6,10}$";
    private static final double WEEKEND_TACO_DISCOUNT = 0.3;

    
    private String day;
    private String phoneNumber;
    private boolean adminMode;
    private String password;
    private List<Item> shoppingCart;


    
    public SelfServiceCheckout(String day, String phoneNumber, String password) {
        this.validateDay(day);
        this.day = day;

        if (!this.validatePhoneNumber(phoneNumber)) {
            throw new IllegalArgumentException("Not a valid phone number");
        }
        if (!this.validatePassword(password)) {
            throw new IllegalArgumentException("Not a valid password");
        }

        this.phoneNumber = phoneNumber;
        this.password = password;
        this.adminMode = false;
        this.shoppingCart = new ArrayList<>();
    }

    public void setPhoneNumber(String phoneNumber) {
        if (!this.validatePhoneNumber(phoneNumber)) {
            throw new IllegalArgumentException("Not a valid phone number");
        }

        this.phoneNumber = phoneNumber;
    }

    public void enableAdminMode(String password) {
        if (this.adminMode) {
            throw new IllegalStateException("AdminMode already set!");
        }
        if (!this.password.equals(password)) {
            throw new IllegalArgumentException("Wrong password!");
        }
        this.adminMode = true;
    }

    public void scanItem(Item item) {
        this.shoppingCart.add(item);
        System.out.println(item.getName() + ": " + item.getPrice() + "kr");
    }

    public void scanItems(List<Item> items) {
        for (Item item : items) {
            this.scanItem(item);
        }
    }

    public void removeFromCart(int index) {
        if (!adminMode) {
            throw new IllegalStateException("Only admins can remove!");
        }
        this.shoppingCart.remove(index);
    }

    public boolean isMember(){
        return this.phoneNumber != null;
    }

    public double getDiscountForItem(Item item) {
        if (!item.getCategory().equals("taco")) {
            return 0.0;
        }
        if (!(this.day.equals("fri") || this.day.equals("sat"))) {
            return 0.0;
        }
        if (!isMember()) {
            return 0.0;
        }
        return item.getPrice() * WEEKEND_TACO_DISCOUNT;
    }

    public double getPriceForItem(Item item) {
        return item.getPrice() - this.getDiscountForItem(item);
    }

    public double getTotalPriceForCart() {
        double totalPrice = 0.0;
        for (Item item : this.shoppingCart) {
            totalPrice += getPriceForItem(item);
        }
        return totalPrice;
    }

    public double getTotalMVAForCart() {
        double totalMVA = 0.0;
        for (Item item : this.shoppingCart) {
            totalMVA += item.getMVA(getPriceForItem(item));
        }
        return totalMVA;
    }

    private int numIdenticalItems(Item item) {
        int count = 0;
        for (Item iterative_item : this.shoppingCart) {
            if (iterative_item.equals(item)) {
                count++;
            }
        }
        return count;
    }

    // Interne valideringsmetoder

    private boolean validatePhoneNumber(String phoneNumber) {
        if (phoneNumber == null) {
            return true;
        }
        String cleanPhoneNumber = phoneNumber.replaceAll("\\s", "");

        if (cleanPhoneNumber.startsWith("0047")) {
            if (!(cleanPhoneNumber.startsWith("00479") || cleanPhoneNumber.startsWith("00474"))) {
                return false;
            }

            if (cleanPhoneNumber.length() != 12) {
                return false;
            }
        } else if (cleanPhoneNumber.startsWith("+47")) {
            if (!(cleanPhoneNumber.startsWith("+479") || cleanPhoneNumber.startsWith("+474"))) {
                return false;
            }

            if (cleanPhoneNumber.length() != 11) {
                return false;
            }
        } else {
            return false;
        }

        String subCleanPhoneNumber = cleanPhoneNumber.substring(cleanPhoneNumber.length() - 8);

        char[] chars = subCleanPhoneNumber.toCharArray();

        for (char c : chars) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }

        return true;
    }

    private void validateDay(String day) {
        if (!DAYS.contains(day)) {
            throw new IllegalArgumentException("Not a valid day");
        }
    }

    private boolean validatePassword(String password) {
        return password.matches(PASSWORD_REGEX);
    }

    @Override
    public String toString() {
        List<Item> printedItems = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        sb.append("=================================================\n");
        sb.append(String.format("%-20s %-10s %-10s %-10s \n", "Hva", "Pris", "MVA", "Total"));

        //Implementer logikk her
        for (Item item : this.shoppingCart) {
            if (printedItems.contains(item)) {
                continue;
            }
            int count = numIdenticalItems(item);
            String name = item.getName();
            double priceWithMVA = getPriceForItem(item);
            double salesprice = count * item.getPriceWithoutMVA(priceWithMVA);
            double MVA = count * item.getMVA(priceWithMVA);
            double total = count * priceWithMVA;
            sb.append(String.format("%-20s %-10.2f %10.2f %10.2f\n", count + "x" + name, salesprice, MVA, total));
            printedItems.add(item);
        }

        sb.append("-------------------------------------------------\n");
        sb.append(String.format("%-32s %-10.2f\n", "Total MVA", this.getTotalMVAForCart()));
        sb.append(String.format("%-32s %-10.2f\n", "Total", this.getTotalPriceForCart()));
        sb.append("\n");
        sb.append("      Takk for at du handlet\n");
        sb.append("          hos oss i OOP!\n");
        sb.append("=================================================\n");
        return sb.toString();
    }

    public static void main(String[] args) {
        SelfServiceCheckout s1 = new SelfServiceCheckout("sat", "+47 41009110", "pass123");

        Item item1 = new Item("Tortilla", 13, "taco");
        Item item2 = new Item("Salsa", 20, "taco");
        Item item3 = new Item("Melk", 25, "meieri");

        s1.scanItem(item1);
        s1.scanItems(Arrays.asList(item1, item2, item3));

        System.out.println("s1 size before: " + s1.shoppingCart.size());

        s1.enableAdminMode("pass123");
        s1.removeFromCart(0);
        System.out.println("s1 size after: " + s1.shoppingCart.size());

        System.out.println(s1.isMember());


        SelfServiceCheckout s2 = new SelfServiceCheckout("fri", null, "pass123");

        System.out.println("s1 pris Tortilla: " + s1.getPriceForItem(item1));
        System.out.println("s2 pris Tortilla: " + s2.getPriceForItem(item1));
        System.out.println("s1 discount Tortilla: " + s1.getDiscountForItem(item1));
        System.out.println("s2 discount Tortilla: " + s2.getDiscountForItem(item1));


        s2.scanItems(Arrays.asList(item1, item2, item3));
        System.out.println("s1 total: " + s1.getTotalPriceForCart());
        System.out.println("s2 total: " + s2.getTotalPriceForCart());

        System.out.println("s1 total MVA: " + s1.getTotalMVAForCart());
        System.out.println("s2 total MVA: " + s2.getTotalMVAForCart());

        s1.scanItem(item1);
        s2.scanItem(item1);
        
        System.out.println(s1);
        System.out.println(s2);
    }
}


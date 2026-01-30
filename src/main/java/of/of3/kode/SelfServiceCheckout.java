package of.of3.kode;

import java.util.Arrays;
import java.util.List;

public class SelfServiceCheckout {

    private static final List<String> DAYS = List.of("mon", "tue", "wed", "thu", "fri", "sat", "sun");
    private static final String PASSWORD_REGEX = "^(?=.*[0-9])(?=.*[a-zA-Z]).{6,10}$";

    
    private String day;
    private String phoneNumber;


    
    public SelfServiceCheckout(String day, String phoneNumber) {
        this.validateDay(day);
        this.day = day;

        if (!this.validatePhoneNumber(phoneNumber)) {
            throw new IllegalArgumentException("Not a valid phone number");
        }

        this.phoneNumber = phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (!this.validatePhoneNumber(phoneNumber)) {
            throw new IllegalArgumentException("Not a valid phone number");
        }

        this.phoneNumber = phoneNumber;
    }

    // Interne valideringsmetoder

    private boolean validatePhoneNumber(String phoneNumber) {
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

        @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=================================================\n");
        sb.append(String.format("%-20s %-10s %-10s %-10s \n", "Hva", "Pris", "MVA", "Total"));

        //Implementer logikk her

        sb.append("-------------------------------------------------\n");
        // sb.append(String.format("%-32s %-10.2f\n", "Total MVA", this.getTotalMVAForCart()));
        // sb.append(String.format("%-32s %-10.2f\n", "Total", this.getTotalPriceForCart()));
        sb.append("\n");
        sb.append("      Takk for at du handlet\n");
        sb.append("          hos oss i OOP!\n");
        sb.append("=================================================\n");
        return sb.toString();
    }

    public static void main(String[] args) {
        // SelfServiceCheckout s1 = new SelfServiceCheckout("mon", "+47 41009110", "pass123");

        // System.out.println(s1.isMember());

        // Item item1 = new Item("Tortilla", 13, "taco");
        // Item item2 = new Item("Salsa", 20, "taco");
        // Item item3 = new Item("Melk", 25, "meieri");

        // s1.scanItem(item1);
        // s1.scanItems(Arrays.asList(item1, item2, item3));

        // System.out.println("s1 size before: " + s1.shoppingCart.size());

        // s1.enableAdminMode("pass123");
        // s1.removeFromCart(0);
        // System.out.println("s1 size after: " + s1.shoppingCart.size());


        // SelfServiceCheckout s2 = new SelfServiceCheckout("fri", null, "pass123");

        // System.out.println("s1 pris Tortilla: " + s1.getPriceForItem(item1));
        // System.out.println("s2 pris Tortilla: " + s2.getPriceForItem(item1));
        // System.out.println("s1 discount Tortilla: " + s1.getDiscountForItem(item1));
        // System.out.println("s2 discount Tortilla: " + s2.getDiscountForItem(item1));


        // s2.scanItems(Arrays.asList(item1, item2, item3));
        // System.out.println("s1 total: " + s1.getTotalPriceForCart());
        // System.out.println("s2 total: " + s2.getTotalPriceForCart());

        // System.out.println("s1 total MVA: " + s1.getTotalMVAForCart());
        // System.out.println("s2 total MVA: " + s2.getTotalMVAForCart());

        // System.out.println(s1);
        // System.out.println(s2);
    }
}

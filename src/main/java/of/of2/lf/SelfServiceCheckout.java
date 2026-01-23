package of.of2.lf;

import java.util.List;

public class SelfServiceCheckout {
    private String day;
    private static final List<String> days = List.of("mon", "tue", "wed", "thu", "fri", "sat", "sun");
    private String phoneNumber;
    private double totalPrice = 0.0;

    public SelfServiceCheckout(String day) {
        validateDay(day);
        this.day = day;
    }

    public void setPhoneNumber(String phoneNumber) {
        validatePhoneNumber(phoneNumber);
        this.phoneNumber = phoneNumber;
    }
    
    private void validateDay(String day) {
        if (!SelfServiceCheckout.days.contains(day)) {
            throw new IllegalArgumentException("Not valid day");
        }
    }

    private void validatePhoneNumber(String phoneNumber) {
        if (!(phoneNumber.startsWith("+47") || phoneNumber.startsWith("0047"))) {
            throw new IllegalArgumentException("Phonenumber needs to start with +47 or 0047");
        }

        if (phoneNumber.startsWith("+47")) {
            phoneNumber = phoneNumber.substring(3);
        } else {
            // Hvis man havner her vet man at telefonnummer starter med 0047, fjerner da de 4 første i strengen
            phoneNumber = phoneNumber.substring(4);
        }

        phoneNumber = phoneNumber.replace(" ", "");

        if (phoneNumber.length() != 8) {
            System.out.println(phoneNumber);
            throw new IllegalArgumentException("Unvalid phonenumber length");
        }

        if (!(phoneNumber.startsWith("9") || phoneNumber.startsWith("4"))) {
            throw new IllegalArgumentException("Unvalid phonenumber startdigit");
        }

    }

    public void scanItem(String name, double price, int amount) {
        double totalprice = price * amount;

        if (this.phoneNumber != null && this.day.equals("thu")) {
            totalprice *= 0.9;
        }

        System.out.println(amount + " * " + name + ": " + totalprice + "kr");
    }

    public static void main(String[] args) {
        SelfServiceCheckout checkout = new SelfServiceCheckout("thu");


        // checkout.setPhoneNumber("004794344324"); //OK
        //  checkout.setPhoneNumber("+4694344324"); //Wrong start
        //  checkout.setPhoneNumber("+479434432"); //Wrong length
        // checkout.setPhoneNumber("+477434432"); //Wrong startdigit
        // checkout.setPhoneNumber("+47 943 443 24"); //OK


        checkout.setPhoneNumber("+4794344324");
        checkout.scanItem("Sjokolade", 25, 2);
    }

    
}

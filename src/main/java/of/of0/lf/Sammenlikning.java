package of.of0.lf;

public class Sammenlikning {
    public boolean sammenlikn(String a, String b){
        String a_start = a.substring(0, 3);
        String b_start = b.substring(0, 3);
        return a_start.equalsIgnoreCase(b_start);
    }

    public static void main(String[] args) {
        Sammenlikning s = new Sammenlikning();
        boolean erLik = s.sammenlikn("BRemaskin", "bRed");
        System.out.println(erLik);
    }
}

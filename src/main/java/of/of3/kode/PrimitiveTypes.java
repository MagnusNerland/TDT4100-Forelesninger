package of.of3.kode;

public class PrimitiveTypes {
    public static void main(String[] args) {

        //primitiv
        int myNumber1 = 0;
        System.out.println(myNumber1);

        //wrapper
        Integer myNumber2 = 0;
        System.out.println(myNumber2);

        //wrapper (fungerer)
        Integer myNumber3 = null;
        System.out.println(myNumber3);

        //primitiv (fungerer ikke)
        // int myNumber4 = null;

        //primitiv, bruker wrapper-metode
        int myNumber4 = Integer.parseInt("123");
        System.out.println(myNumber4);
    }
}

package forelesning.uke10.unntak;

import java.io.IOException;


/**
 * Målet med denne klassen er å vise at unntak finnes i et hierarki, der noen er 'spesialiseringer'
 * av andre. Hvis du kaller method1 med 'hei' vil denne feile. Hvis du legger inn en try i method2
 * (koden som nå er kommentert ut) så vil denne plukke den opp unntaket i stedet for at den går 
 * videre til method1. 
 */
public class Unntakshierarki {

    private static void method3(String str) {
        double d = Double.valueOf(str);
        System.out.println("Made number: "+d);
    }

    private static void method2(String str)  {
        method3(str);

        // try {
        //     method3(str);
        // } catch (IllegalArgumentException e) { // Trykk på unntaket, c-s-P 'show type hierarchy'
        //     System.out.println("Meep method2, IllegalArgumentException");
        // }
    }

    private static void method1(String str) {
        try {
            method2(str);
        } catch (NumberFormatException e) { // Trykk på unntaket, c-s-P 'show type hierarchy'
            System.out.println("Meg fikse");
        }
    }
    
    public static void main(String[] args) {
        // method1("3");
        method1("hei");
        // throw new RuntimeException(); marker unntaket, c-s-P 'show type hierarchy'.

    }
}

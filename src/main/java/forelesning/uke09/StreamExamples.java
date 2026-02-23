package forelesning.uke09;

import java.util.*;
import java.util.stream.*;

public class StreamExamples {

    public static void main(String[] args) {
        List<String> navn = List.of("Ada", "Per", "Anne", "Pia", "Ole", "Ada");

        // 1) filter + map + sorted + collect
        List<String> resultat = navn.stream()
                .filter(n -> n.length() >= 3)     // behold elementer som matcher
                .map(String::toUpperCase)         // transformer hvert element
                .sorted()                         // sorter
                .toList();                        // samle til liste

        System.out.println("resultat: " + resultat);

        // 2) distinct + limit + skip
        List<String> unikeTo = navn.stream()
                .distinct()                       // fjern duplikater
                .skip(1)                        // hopp over første
                .limit(2)                 // ta neste to
                .toList();

        System.out.println("unikeTo: " + unikeTo);

        // 3) terminal-operasjoner: count, anyMatch, allMatch, findFirst
        long antall = navn.stream().count();
        boolean finnesAda = navn.stream().anyMatch("Ada"::equals);
        boolean alleMinst3 = navn.stream().allMatch(n -> n.length() >= 3);
        Optional<String> første = navn.stream().findFirst();

        System.out.println("count: " + antall);
        System.out.println("anyMatch Ada: " + finnesAda);
        System.out.println("allMatch length>=3: " + alleMinst3);
        System.out.println("findFirst: " + første.orElse("(tom)"));

        // 4) reduce (summering)
        int sumLengde = navn.stream()
                .map(String::length)
                .reduce(0, Integer::sum);

        System.out.println("sumLengde: " + sumLengde);

        // 5) groupingBy (samle i map)
        Map<Integer, List<String>> gruppertPåLengde = navn.stream()
                .collect(Collectors.groupingBy(String::length));

        System.out.println("groupingBy length: " + gruppertPåLengde);
    }
}

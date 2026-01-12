package of.of0.lf;

import java.util.ArrayList;
import java.util.List;

public class Lister {
    public static void main(String[] args) {
        ArrayList<String> strings = new ArrayList<>();
        strings.add("Mathias");
        strings.add("Dag Olav");
        strings.add("Børge");
        String elem2 = strings.get(1);
        System.out.println(elem2);

        ArrayList<Double> nums = new ArrayList<>(List.of(2.,1.2,5.));
        System.out.println(nums.size());
    }
}

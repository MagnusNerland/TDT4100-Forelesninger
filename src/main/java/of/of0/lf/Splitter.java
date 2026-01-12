package of.of0.lf;

import java.util.ArrayList;
import java.util.Arrays;

public class Splitter {
    public ArrayList<String> split(String str, String s){
        String[] splitted = str.split(s);
        ArrayList<String> result = new ArrayList<>(Arrays.asList(splitted));
        return result;
    }

    public static void main(String[] args) {
        Splitter splitter = new Splitter();
        System.out.println(splitter.split("Hakuna Matata", "a"));
    }
}

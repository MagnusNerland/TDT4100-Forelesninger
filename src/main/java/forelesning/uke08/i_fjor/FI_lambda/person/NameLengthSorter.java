package forelesning.uke08.i_fjor.FI_lambda.person;

import java.util.Comparator;

public class NameLengthSorter implements Comparator<Person>{

    @Override
    public int compare(Person o1, Person o2) {
        return o1.getName().length()-o2.getName().length();
    }

}

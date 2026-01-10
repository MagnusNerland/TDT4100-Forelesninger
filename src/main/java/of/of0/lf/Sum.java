package of.of0.lf;

import java.util.ArrayList;
import java.util.List;

public class Sum {
    public int sumPosOdd(ArrayList<Integer> ints){
        int sum = 0;
        for (Integer integer : ints) {
            if (integer > 0 && integer % 2 == 1) {
                sum += integer;
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>(List.of(2, -3, 5, -1, 7, 6, 4));

        Sum s = new Sum();
        int ans = s.sumPosOdd(nums);
        System.out.println(ans);
    }
}

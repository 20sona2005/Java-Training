import java.util.*;

class ListNum {
    public static void main(String[] args) {

        List<Integer> l1 = new ArrayList<>();

        l1.add(1);
        l1.add(-2);
        l1.add(20);
        l1.add(50);
        l1.add(-90);
        l1.add(-2);
        l1.add(20);

        List<Integer> positive = new ArrayList<>();
        List<Integer> negative = new ArrayList<>();

        for (Integer num : l1) {

            if (num >= 0) {
                positive.add(num);
            } else {
                negative.add(num);
            }
        }

        System.out.println("Positive Numbers: " + positive);
        System.out.println("Negative Numbers: " + negative);
    }
}
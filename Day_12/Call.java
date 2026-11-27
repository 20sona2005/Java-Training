
import java.util.*;

public class Call {

    public static void main(String[] arg) {

        Scanner sc = new Scanner(System.in);

        int call = sc.nextInt();

        int cost = 200;

        if (call <= 100) {
            cost = cost + (call * 5);
        }

        else if (call > 100 && call <= 200) {
            cost = cost + (100 * 5) + (call - 100) * 4;
        }

        else if (call > 200 && call <= 300) {
            cost = cost + (100 * 5) + (100 * 4)
                    + (call - 200) * 3;
        }

        else if (call > 300 && call <= 400) {
            cost = cost + (100 * 5) + (100 * 4)
                    + (100 * 3) + (call - 300) * 2;
        }

        else {
            cost = cost + (100 * 5) + (100 * 4)
                    + (100 * 3) + (100 * 2)
                    + (call - 400) * 1;
        }

        System.out.print(cost);

    }
}

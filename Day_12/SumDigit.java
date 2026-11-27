
import java.util.*;

public class SumDigit {

    public static void main(String[] arg) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        int sum = 0;

        while(num > 0) {

            int rem = num % 10;

            sum = sum + rem;

            num = num / 10;
        }

        System.out.print("Sum of digits = " + sum);
    }
}

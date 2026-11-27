
import java.util.*;

public class ReverseDigit {

    public static void main(String[] arg) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        int rev = 0;

        while(num > 0) {

            int rem = num % 10;

            rev = (rev * 10) + rem;

            num = num / 10;
        }

        System.out.print("Reverse = " + rev);
    }
}

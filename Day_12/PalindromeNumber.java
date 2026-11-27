
import java.util.*;

public class PalindromeNumber {

    public static void main(String[] arg) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        int temp = num;
        int rev = 0;

        while(num > 0) {

            int rem = num % 10;

            rev = (rev * 10) + rem;

            num = num / 10;
        }

        if(temp == rev) {
            System.out.print("Palindrome");
        }
        else {
            System.out.print("Not Palindrome");
        }
    }
}

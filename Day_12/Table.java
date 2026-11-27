
import java.util.*;

public class Table {

    public static void main(String[] arg) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        for(int i = 1; i <= 10; i++) {

            System.out.println(num + " x " + i + " = " + (num * i));

        }

         int i = 1;

        while(i <= 10) {

            System.out.println(num + " x " + i + " = " + (num * i));

            i++;
        }

        int j = 1;

        do {

            System.out.println(num + " x " + j + " = " + (num * j));

            j++;

        } while(j <= 10);

    }
}



public class TenPrimeNum {
    public static void main(String[] args) {

        int count = 0;
        int num = 2;

        while (count < 10) {

            boolean flag = true;

            for (int i = 2; i <= num / 2; i++) {

                if (num % i == 0) {
                    flag = false;
                    break;
                }
            }

            if (flag == true) {
                System.out.println(num);
                count++;
            }

            num++;
        }
    }
}



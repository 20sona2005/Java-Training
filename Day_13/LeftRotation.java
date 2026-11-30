

public class LeftRotation {

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};
        int k = 2;

        int n = arr.length;

        k = k % n;

        int[] result = new int[n];

        int index = 0;

        for (int i = k; i < n; i++) {
            result[index] = arr[i];
            index++;
        }

        for (int i = 0; i < k; i++) {
            result[index] = arr[i];
            index++;
        }

        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }
    }


}

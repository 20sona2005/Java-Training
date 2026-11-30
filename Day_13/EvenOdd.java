

public class EvenOdd {

    public static void main(String[] args) {

        int[] arr = {11, 20, 15, 8, 7, 12, 9};

        int[] result = new int[arr.length];
        int index = 0;

        
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                result[index] = arr[i];
                index++;
            }
        }

        
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                result[index] = arr[i];
                index++;
            }
        }

        // Print the result
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }

}

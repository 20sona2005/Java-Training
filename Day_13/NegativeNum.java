public class NegativeNum {

    public static void main(String[] args) {

        int[] arr = {10, -5, 20, -8, 15, -2};

        int[] result = new int[arr.length];

        int index = 0;

        
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] < 0) {
                result[index] = arr[i];
                index++;
            }
        }

        
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] >= 0) {
                result[index] = arr[i];
                index++;
            }
        }

       
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }


}

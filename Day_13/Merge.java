
import java.util.Arrays;
public class Merge {

    public static void main(String[] args) {

        int[] A = {5, 2, 8};
        int[] B = {1, 9, 3};

        int[] C = new int[A.length + B.length];

        int index = 0;

       
        for (int i = 0; i < A.length; i++) {
            C[index] = A[i];
            index++;
        }

        
        for (int i = 0; i < B.length; i++) {
            C[index] = B[i];
            index++;
        }

        
        Arrays.sort(C);

        
        System.out.println(Arrays.toString(C));
    }


}

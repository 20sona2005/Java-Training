

public class CommonElements {

    public static void main(String[] args) {

        int[] A = {10, 20, 30, 40, 50};
        int[] B = {30, 40, 60, 70};

        for (int i = 0; i < A.length; i++) {

            for (int j = 0; j < B.length; j++) {

                if (A[i] == B[j]) {
                    System.out.print(A[i] + " ");
                    break;
                }
            }
        }
    }


}

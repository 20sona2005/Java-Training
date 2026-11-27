
public class Equal {
    public static void main(String[] args) {
        String str1 = "HELLO";
        String str2 = new String("HELLO");

        if (str1==str2) {
            System.out.println("The strings are equal.");
        } else {
            System.out.println("The strings are not equal.");
        }
    }
}


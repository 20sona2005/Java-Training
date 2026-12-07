import java.util.*;

class MainStack {
    public static void main(String[] args) {

        String str = "we will work on java";

        Stack<Character> sk = new Stack<>();

        String result = "";

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch != ' ') {
                sk.push(ch);
            }
            else {
                while (sk.size() > 0) {
                    result = result + sk.pop();
                }

                result = result + " ";
            }
        }

        while (sk.size() > 0) {
            result = result + sk.pop();
        }

        System.out.println(result);
    }
}
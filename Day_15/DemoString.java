public class DemoString {
    public static void main(String[] args) {

         StringBuffer sb = new StringBuffer("Hello");

        sb.append(" Java");

        System.out.println(sb);

        StringBuilder s = new StringBuilder("Hello");

        s.append(" World");

        System.out.println(s);


       
        String str1 = "asha";
        String str2 = "asha";

        System.out.println(str1 == str2);  

       
        String str3 = new String("asha");
        String str4 = new String("asha");

        System.out.println(str3 == str4);       
        System.out.println(str3.equals(str4)); 




    }
}
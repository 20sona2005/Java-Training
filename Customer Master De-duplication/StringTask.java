// TASK 3

public class StringTask {

    public static void main(String[] args) {

        // 1. trim()
        String name = "  Arun Kumar  ";

        System.out.println("Original Name: " + name);
        System.out.println("After trim: " + name.trim());


        // 2. toUpperCase()
        String city = "chennai";

        System.out.println("Uppercase: " + city.toUpperCase());


        // 3. toLowerCase()
        String email = "ARUN@GMAIL.COM";

        System.out.println("Lowercase: " + email.toLowerCase());


        // 4. length()
        String course = "Java";

        System.out.println("Length: " + course.length());


        // 5. charAt()
        System.out.println("First Character: " + course.charAt(0));


        // 6. replace()
        String message = "Welcome Java";

        System.out.println("After Replace: " + message.replace("Java", "Python"));


        // 7. substring()
        String word = "Programming";

        System.out.println("Substring: " + word.substring(0, 7));


        // 8. split()
        String fruits = "Apple,Banana,Mango";

        String[] fruitList = fruits.split(",");

        System.out.println("Fruits:");

        for (String fruit : fruitList) {
            System.out.println(fruit);
        }


        // 9. String Immutability
        String language = "Welcome Java";
        
        language.replace("Java", "Python");

        System.out.println("Original String: " + language);

        language = language.replace("Java", "Python");

        System.out.println("Updated String: " + language);


        // 10. String Constant Pool
        String s1 = "Hello";
        String s2 = "Hello";
        String s3 = new String("Hello");

        System.out.println(s1 == s2);
        System.out.println(s1 == s3);
        System.out.println(s1.equals(s3));

    }
}
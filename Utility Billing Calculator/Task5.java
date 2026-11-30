
public class Task5 {

    public static void main(String[] args) {

        // Integer Division

        System.out.println("----- INTEGER DIVISION -----");

        int a = 5;
        int b = 2;

        int result1 = a / b;

        System.out.println("Integer Division: " + result1);

        double result2 = (double) a / b;

        System.out.println("Correct Division: " + result2);


        // Integer Overflow

        System.out.println("\n----- INTEGER OVERFLOW -----");

        int maxValue = Integer.MAX_VALUE;

        System.out.println("Maximum Integer Value: " + maxValue);

        int overflow = maxValue + 1;

        System.out.println("After Overflow: " + overflow);

        // Correct handling using long

        long correctValue = (long) Integer.MAX_VALUE + 1;

        System.out.println("Correct Value using long: " + correctValue);


        //  Double to Integer Conversion

        System.out.println("\n----- DOUBLE TO INT CASTING -----");

        double price = 199.99;

        int convertedPrice = (int) price;

        System.out.println("Original Double Value: " + price);

        System.out.println("After Casting to int: " + convertedPrice);

        // Correct handling using Math.round()

        long roundedPrice = Math.round(price);

        System.out.println("Rounded Value: " + roundedPrice);
    }
}

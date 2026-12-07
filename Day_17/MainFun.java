package Day_17;

import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class MainFun {
    public static void main(String[] args) {

    Consumer<String> c = name -> System.out.println("Hi "+name);
    c.accept("Sona");

    Consumer<String> c1 = product -> System.out.println("Order Placed: " + product);

    Consumer<String> c2 = product -> System.out.println("Shipping Started: " + product);

    c1.andThen(c2).accept("Laptop");

    Supplier<String> s = () -> "Patient registration completed";

    System.out.println(s.get());

    BiFunction<Integer,Double,Double> Bonus=(a,b)-> a*b;
	
	System.out.println(Bonus.apply(35000,0.05));

    BiPredicate<Integer, Integer> bp = (balance, amount) -> balance >= amount && amount <= 20000;

    System.out.println(bp.test(50000, 15000) ? "Withdrawal Successful" : "Withdrawal Failed");

    UnaryOperator<Integer> uo = (x)-> x*x;
 
    System.out.println(uo.apply(4));

    BinaryOperator<Integer> b = (balance, transferAmount) -> balance - transferAmount;

    System.out.println("Remaining Balance: " + b.apply(25000, 5000));

      

    }
}


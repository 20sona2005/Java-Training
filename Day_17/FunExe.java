package Day_17;

import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.BinaryOperator;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;

public class FunExe {
    public static void main(String[] args) {

    Predicate<Integer> p1 = price -> price >= 500;
    Predicate<Integer> p2 = price -> price <= 5000;

        
    Predicate<Integer> p3 = p1.and(p2);
        System.out.println("AND: " + p3.test(2000));

       
    Predicate<Integer> p4 = p1.or(p2);
        System.out.println("OR: " + p4.test(200));

       
    Predicate<Integer> p5 = p3.negate();
    System.out.println("NEGATE: " + p5.test(4000));

    Predicate<Integer> pp1 = age -> age > 25;
    Predicate<Integer> pp2 = experience -> experience > 3;

    Predicate<Integer> pp3 = pp1.and(pp2);
    System.out.println("AND: " + (pp1.test(30) && pp2.test(5)));

    Predicate<Integer> pp4 = pp1.or(pp2);
    System.out.println("OR: " + (pp1.test(20) || pp2.test(5)));

    Predicate<Integer> pp5 = pp1.negate();
    System.out.println("NEGATE: " + pp5.test(20));

    UnaryOperator<Integer> u = balance -> balance + (balance * 5 / 100);

    System.out.println("New Balance: " + u.apply(10000));

    BinaryOperator<Integer> b = (bill1, bill2) -> bill1 > bill2 ? bill1 : bill2;

    System.out.println("Higher Bill: " + b.apply(1500, 2000));

    BiFunction<Integer, Integer, Integer> bf = (price, quantity) -> price * quantity;

    System.out.println("Total Amount: " + bf.apply(500, 4));

    BiPredicate<Integer, Integer> bp =(entrance, interview) -> entrance >= 60 && interview >= 50;

    System.out.println(bp.test(75, 65) ? "Eligible for Admission" : "Not Eligible for Admission");

    }
    
}

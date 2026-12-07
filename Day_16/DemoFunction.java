package Day_16;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

class DemoFunction {
    public static void main(String[] args) {


	Predicate<Integer> p1 = age -> age <= 18;
	Predicate<Integer> p2 = age -> age >=60;
 
	
    Predicate<Integer> p4=p1.or(p2);

    System.out.println(p4.negate().test(70));

    Function<Double , Double> bonus = salary ->  0.05*salary;
    System.out.println(bonus.apply(10000.0));


    Function<Integer, Integer> f1 = x -> x - 4;

    Function<Integer, Integer> f2 = x -> x / 2;

    System.out.println(f1.compose(f2).apply(20));

    System.out.println(f1.andThen(f2).apply(20));


    Consumer<String> c = name -> System.out.println("Hi "+name);

    c.accept("Sona");
	  

    }
}
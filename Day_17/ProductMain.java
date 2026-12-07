package Day_17;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ProductMain {

    public static void main(String[] args) {

        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product(101, "Laptop", 55000, 10, "Delhi"));
        products.add(new Product(102, "Mouse", 500, 50, "Mumbai"));
        products.add(new Product(103, "Keyboard", 1200, 30, "Pune"));
        products.add(new Product(104, "Monitor", 12000, 15, "Delhi"));
        products.add(new Product(105, "Printer", 8500, 8, "Chennai"));
        products.add(new Product(106, "Mobile", 25000, 20, "Mumbai"));
        products.add(new Product(107, "Tablet", 18000, 12, "Pune"));
        products.add(new Product(108, "Headphones", 2000, 40, "Delhi"));
        products.add(new Product(109, "Speaker", 3500, 25, "Chennai"));
        products.add(new Product(110, "Webcam", 1500, 18, "Mumbai"));

       // products.stream().forEach((p)->System.out.println(p.getName()+" "+p.getPrice()));

       //products.stream().filter((p)->p.getPid()==104).forEach((p)->System.out.println(p.toString()));

       // products.stream().filter((p)->p.getCity().equals("Delhi")).forEach((p)->System.out.println(p.toString()));

       // products.stream().filter((p)->p.getPrice()>=20000 && p.getPrice()<=30000).forEach((p)->System.out.println(p.getName()));

       //products.stream().filter((p)->p.getName().equals("Printer")).forEach((p)->System.out.println(p.getPrice()));

       //products.stream().filter((p)->p.getPrice()>=20000).map((p)-> p.getName() +" "+ (p.getPrice()*10/100))
    	        //.forEach((p)-> System.out.println(p.toString()));

       // products.stream().filter((p)->p.getCity().equals("Mumbai")||p.getCity().equals("Delhi")).map((p)-> p.getPid() +" "+ (p.getPrice()*5/100))
                //.forEach((p)-> System.out.println(p.toString()));

 
      // List<String> list = products.stream()
        //.filter(p -> p.getCity().equals("Delhi")||p.getCity().equals("Chennai"))
        //.map(p -> p.getName())
       // .collect(Collectors.toList()); 

      // System.out.println(list);

      //products.stream()
        //.sorted(Comparator.comparing(p -> p.getName()))
        //.forEach(p -> System.out.println(p.toString()));

     //products.stream()
        //.sorted(Comparator.comparing(p -> p.getCity()))
        //.forEach(p -> System.out.println(p.toString()));

     //products.stream().map((p)-> p.getCity()).distinct().forEach((p)->System.out.println(p.toString()));

     Map <String, Double>result=  products.stream().collect(Collectors.groupingBy((p)-> p. getCity(),Collectors.summingDouble((p)->p.getPrice())));
    	        
     System.out.println(result);


    }
}
package Day_17;

import java.util.ArrayList;
import java.util.List;


public class StreamMain {
    public static void main(String[] args) {
        
        List <Integer> sales= new ArrayList();
    	    	
    	    	sales.add(20000);
                sales.add(3000);
                sales.add(40000);
                sales.add(60000);
                sales.add(70000);
                sales.add(-4000);
                sales.add(-100);
    	    	
    	    	
    	    	sales.stream().filter((i)-> i>=20000).forEach((i)->System.out.println(i));

                sales.stream().filter((i)-> i%5==0).forEach((i)->System.out.println(i));

                sales.stream().filter((i)-> i<20000).forEach((i)->System.out.println(i));
 
                sales.stream().filter((i)-> i>=10000 && i<=30000).forEach((i)->System.out.println(i));


    }
}

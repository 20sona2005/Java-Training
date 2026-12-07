package Day_18;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class MainTime {
     public static void main(String[] args) {

        LocalDateTime now = LocalDateTime.now();

        System.out.println("Current: " + now);

        LocalDateTime future = now.plusDays(5);

        System.out.println("After 5 days: " + future);

        LocalDateTime past = now.minusDays(2);

        System.out.println("Before 2 days: " + past);

        LocalDateTime date = LocalDateTime.of(2026, 12, 4, 10, 30);

        System.out.println(date);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        String result = now.format(formatter);

        System.out.println(result);

        

        String str = "2026-12-04T10:30:00";

        LocalDateTime d = LocalDateTime.parse(str);

        System.out.println(d);



        String str1 = "04-12-2026 10:30:00";

        DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        LocalDateTime date2 = LocalDateTime.parse(str1, formatter1);

        System.out.println(date2);


    }
}

package Day_19;

/*class SeatAvailability extends Thread
{
    boolean available = false;
 
    public void run()
    {
        System.out.println("Checking seat availability...");
 
        try
        {
            Thread.sleep(4000);
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }
 
        // Change to true to test seat availability
        available = true;
 
        if(available)
        {
            System.out.println("Seat is available!");
        }
        else
        {
            System.out.println("Sorry! No seats available.");
        }
    }
}
 
 
class OTPVerification extends Thread
{
    int otp = 1234;
 
    public void run()
    {
        System.out.println("Generating OTP...");
 
        try
        {
            Thread.sleep(4000);
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }
 
        System.out.println("OTP sent successfully.");
        System.out.println("Your OTP is: " + otp);
    }
}
 
 
public class SeatMain
{
    public static void main(String[] args)
    {
        SeatAvailability seat = new SeatAvailability();
 
        // Step 1: Start seat checking
        seat.start();
 
        try
        {
            // Step 2: Wait for seat checking to complete
            seat.join();
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }
 
        // Step 3: Check seat availability
        if(seat.available)
        {
            System.out.println("Proceeding with reservation...");
 
            OTPVerification otp = new OTPVerification();
 
            // Step 4: Start OTP generation
            otp.start();
 
            try
            {
                // Step 5: Wait for OTP generation
                otp.join();
            }
            catch(InterruptedException e)
            {
                System.out.println(e);
            }
 
            // Step 6: Confirm ticket
            System.out.println("OTP verified successfully!");
            System.out.println("Railway ticket confirmed!");
        }
        else
        {
            System.out.println("No reservation possible.");
        }
    }
}*/

class MyThread extends Thread {
 
    public void run() {
        System.out.println("Thread is running...");
    }
}
 
public class Main {
    public static void main(String[] args) throws InterruptedException {
 
        MyThread t = new MyThread();
 
        // Get default thread name
        System.out.println("Default Name: " + t.getName());
 
        // Set thread name
        t.setName("BankingThread");
 
        // Get updated name
        System.out.println("Updated Name: " + t.getName());
 
        // Set priority
        t.setPriority(8);
 
        // Get priority
        System.out.println("Priority: " + t.getPriority());
 
        // Check before starting
        System.out.println("Is Alive: " + t.isAlive());
 
        // Start thread
        t.start();       // payment packing delivey
 
        // Check after starting
        System.out.println("Is Alive: " + t.isAlive());
 
        t.join();
 
        // Check after completion
        System.out.println("Is Alive: " + t.isAlive());
    }
}
 

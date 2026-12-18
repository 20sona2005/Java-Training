package Day_19;

class PrepareOrder implements Runnable
{
    public void run()
    {
        System.out.println("Order Preparation Started");
    }
}

class Delivery implements Runnable
{
    public void run()
    {
        System.out.println("Delivery Person Assigned");
    }
}

class Notification implements Runnable
{
    public void run()
    {
        System.out.println("Order Confirmation Message Sent");
    }
}

public class RunnableMain
{
    public static void main(String[] args)
    {
        Thread t1 = new Thread(new PrepareOrder());
        Thread t2 = new Thread(new Delivery());
        Thread t3 = new Thread(new Notification());

        t1.start();
        t2.start();
        t3.start();

        System.out.println("Food Delivery Application");
    }
}


package Day_19;

class Exam extends Thread
{
    public void run()
    {
        System.out.println("University: Exam is starting...");

        try
        {
            Thread.sleep(5000);
            System.out.println("University: Exam completed!");
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }
    }
}

class Result extends Thread
{
    Exam exam;

    Result(Exam exam)
    {
        this.exam = exam;
    }

    public void run()
    {
        try
        {
            System.out.println("Student: Waiting for exam to complete...");

            exam.join();

            System.out.println("University: Preparing results...");
            Thread.sleep(2000);

            System.out.println("University: Results published!");
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }
    }
}

public class LifeMain
{
    public static void main(String[] args) throws Exception
    {
        Exam exam = new Exam();
        Result result = new Result(exam);

        
        System.out.println("Exam State: " + exam.getState());

        exam.start();
        result.start();

        
        Thread.sleep(1000);
        System.out.println("Exam State: " + exam.getState());

        
        Thread.sleep(500);
        System.out.println("Result State: " + result.getState());

        exam.join();
        result.join();

        
        System.out.println("Exam State: " + exam.getState());
        System.out.println("Result State: " + result.getState());
    }
}

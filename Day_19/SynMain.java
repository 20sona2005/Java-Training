package Day_19;

class MovieTicket {
    int availableTickets = 5;

    synchronized void bookTicket(String name, int tickets) {
        if (availableTickets >= tickets) {
            System.out.println(name + " is booking " + tickets + " tickets.");

            availableTickets = availableTickets - tickets;

            System.out.println("Booking successful!");
            System.out.println("Available tickets: " + availableTickets);
        } else {
            System.out.println("Sorry " + name + ", tickets are not available.");
            System.out.println("Available tickets: " + availableTickets);
        }
    }
}

class Customer extends Thread {
    MovieTicket movie;
    String customerName;
    int tickets;

    Customer(MovieTicket movie, String name, int tickets) {
        this.movie = movie;
        customerName = name;
        this.tickets = tickets;
    }

    public void run() {
        movie.bookTicket(customerName, tickets);
    }
}

public class SynMain {
    public static void main(String[] args) {

        MovieTicket movie = new MovieTicket();

        Customer c1 = new Customer(movie, "Arun", 3);
        Customer c2 = new Customer(movie, "Rahul", 4);

        c1.start();
        c2.start();
    }
}
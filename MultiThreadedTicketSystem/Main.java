import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("========== Event Ticket Booking System ==========");

        System.out.print("Enter Total Tickets: ");
        int totalTickets = scanner.nextInt();

        System.out.print("Enter Number of Users: ");
        int totalUsers = scanner.nextInt();

        // Create Ticket Counter
        TicketCounter counter = new TicketCounter(totalTickets);

        // Create Thread Pool
        ExecutorService executor = Executors.newFixedThreadPool(5);

        // Create Multiple Booking Threads
        for (int i = 1; i <= totalUsers; i++) {

            TicketBooking booking = new TicketBooking(counter, "User-" + i);
            executor.execute(booking);

        }

        executor.shutdown();

        scanner.close();
    }
}
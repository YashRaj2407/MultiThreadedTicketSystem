import java.util.concurrent.locks.ReentrantLock;

public class TicketCounter {

    private int availableTickets;

    private final ReentrantLock lock = new ReentrantLock();

    public TicketCounter(int totalTickets) {

        this.availableTickets = totalTickets;

    }

    public void bookTicket(String userName) {

        lock.lock();

        try {

            if (availableTickets > 0) {

                System.out.println(userName + " successfully booked Ticket No. " + availableTickets);

                availableTickets--;

            } else {

                System.out.println(userName + " could not book a ticket. Tickets Sold Out!");

            }

        } finally {

            lock.unlock();

        }
    }
}
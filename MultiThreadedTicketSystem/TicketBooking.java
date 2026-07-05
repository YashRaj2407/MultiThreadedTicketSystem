public class TicketBooking implements Runnable {

    private TicketCounter counter;

    private String userName;

    public TicketBooking(TicketCounter counter, String userName) {

        this.counter = counter;
        this.userName = userName;

    }

    @Override
    public void run() {

        counter.bookTicket(userName);

    }
}
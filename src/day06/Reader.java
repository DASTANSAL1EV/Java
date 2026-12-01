package day06;

public class Reader {
    private String name;
    private int ticketNumber;

    public Reader(String name, int ticketNumber) {
        this.name = name;
        this.ticketNumber = ticketNumber;
    }

    public String getName() {
        return name;
    }

    public int getTicketNumber() {
        return ticketNumber;
    }

    @Override
    public String toString() {
        return "Reader{name='" + name + "', ticketNumber=" + ticketNumber + "}";
    }
}

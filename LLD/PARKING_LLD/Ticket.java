package LLD.PARKING_LLD;

public class Ticket {

    private int ticketId;
    private Vechicle vehicle;
    private ParkingSpot spot;
    private long entryTime;   // milliseconds

    public Ticket(int ticketId, Vechicle vehicle, ParkingSpot spot) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.spot = spot;
        this.entryTime = System.currentTimeMillis();
    }

    public int getTicketId() {
        return ticketId;
    }

    public long getEntryTime() {
        return entryTime;
    }

    public ParkingSpot getSpot() {
        return spot;
    }

    public Vechicle getVehicle() {
        return vehicle;
    }
}

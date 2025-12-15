package LLD.PARKING_LLD;

public class ParkingChargeCalculator {

    // charge per minute
    private static final int TWO_WHEELER_RATE = 1;   // ₹1 per minute
    private static final int FOUR_WHEELER_RATE = 2;  // ₹2 per minute

    public static int calculateCharge(Ticket ticket) {

        long exitTime = System.currentTimeMillis();
        long durationMillis = exitTime - ticket.getEntryTime();

        long minutes = Math.max(1, durationMillis / (1000 * 60));

        VechicleType type = ticket.getVehicle().getType();

        if (type == VechicleType.TWOWHEELER) {
            return (int) minutes * TWO_WHEELER_RATE;
        } else {
            return (int) minutes * FOUR_WHEELER_RATE;
        }
    }
}

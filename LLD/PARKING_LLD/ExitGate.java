package LLD.PARKING_LLD;

public class ExitGate {

    public void exitVehicle(Ticket ticket) {

        // 1️⃣ Calculate charge
        int amount = ParkingChargeCalculator.calculateCharge(ticket);

        // 2️⃣ Free the parking spot
        ParkingSpot spot = ticket.getSpot();
        spot.isFree = true;

        // 3️⃣ Print bill
        System.out.println("Vehicle Number: " + ticket.getVehicle().numberPlate);
        System.out.println("Ticket ID: " + ticket.getTicketId());
        System.out.println("Parking Charge: ₹" + amount);
        System.out.println("Thank you! Visit again.");
    }
}

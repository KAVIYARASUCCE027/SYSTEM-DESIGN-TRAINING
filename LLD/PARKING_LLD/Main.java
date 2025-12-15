package LLD.PARKING_LLD;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        // 1️⃣ Create parking spots
        ParkingSpot bikeSpot1 = new ParkingSpot(SpotType.TWO_WHEELER_SPOT);
        ParkingSpot carSpot1  = new ParkingSpot(SpotType.FOUR_WHEELER_SPOT);

        List<ParkingSpot> floor1Spots = new ArrayList<>();
        floor1Spots.add(bikeSpot1);
        floor1Spots.add(carSpot1);

        // 2️⃣ Create floor
        Floor floor1 = new Floor(1, floor1Spots);

        List<Floor> floors = new ArrayList<>();
        floors.add(floor1);

        // 3️⃣ Create Entry Gate (initializes ParkingLot singleton)
        Entrygate entryGate = new Entrygate(floors);

        // 4️⃣ Create vehicles
        Vechicle bike = new Vechicle("TN-01-1234", VechicleType.TWOWHEELER);
        Vechicle car  = new Vechicle("TN-01-1237", VechicleType.FOURWHEELER);

        // 5️⃣ Park vehicles
        Ticket bikeTicket = entryGate.issueTicket(bike);
        Ticket carTicket  = entryGate.issueTicket(car);

        if (bikeTicket != null) {
            System.out.println("Two Wheeler parked successfully");
            System.out.println("Ticket ID: " + bikeTicket.getTicketId());
        } else {
            System.out.println("No Two Wheeler spot available");
        }

        if (carTicket != null) {
            System.out.println("Four Wheeler parked successfully");
            System.out.println("Ticket ID: " + carTicket.getTicketId());
        } else {
            System.out.println("No Four Wheeler spot available");
        }

        // 6️⃣ Simulate parking time (2 minutes)
        try {
            System.out.println("\nVehicle is parked for 2 minutes...\n");
            Thread.sleep(1200); // 2 minutes
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 7️⃣ Exit vehicles
        ExitGate exitGate = new ExitGate();

        System.out.println("---- EXIT BIKE ----");
        exitGate.exitVehicle(bikeTicket);

        System.out.println("\n---- EXIT CAR ----");
        exitGate.exitVehicle(carTicket);
    }
}

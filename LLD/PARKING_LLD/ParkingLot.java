package LLD.PARKING_LLD;

import java.util.*;
public class ParkingLot {

    private static ParkingLot instance;
    private List<Floor> floorsInParkingLot;
    private static int ticketid = 1;

    private ParkingLot(List<Floor> floorsInParkingLot) {
        this.floorsInParkingLot = floorsInParkingLot;
    }

    public static ParkingLot getInstance(List<Floor> floors) {
        if (instance == null) {
            instance = new ParkingLot(floors);
        }
        return instance;
    }

    public Ticket parkVehicle(Vechicle vehicle) {
        for (Floor floor : floorsInParkingLot) {
            ParkingSpot spot = floor.findAvailParkingSpot(vehicle.getType());
            if (spot != null) {
                spot.assignVechicle(vehicle);
                return new Ticket(ticketid++, vehicle, spot);
            }
        }
        return null;
    }
}

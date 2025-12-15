package LLD.PARKING_LLD;

import java.util.List;

class Entrygate {

    private ParkingLot lot;

    
    public Entrygate(List<Floor> floors) {
        this.lot = ParkingLot.getInstance(floors);
    }

    public Ticket issueTicket(Vechicle vehicle) {
        return lot.parkVehicle(vehicle);
    }
}

package LLD.PARKING_LLD;
import java.util.List;

public class Floor {

    List<ParkingSpot> spotsOntheFloor;
    int floor;

    public Floor(int floor, List<ParkingSpot> spotsOntheFloor) {
        this.floor = floor;
        this.spotsOntheFloor = spotsOntheFloor;
    }

   public ParkingSpot findAvailParkingSpot(VechicleType type) {
    for (ParkingSpot spot : spotsOntheFloor) {
        if (spot.isFree && spot.spotype.canFit(type)) {
            return spot;
        }
    }
    return null;
}
}

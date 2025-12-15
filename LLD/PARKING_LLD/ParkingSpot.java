package LLD.PARKING_LLD;

public class ParkingSpot {

    boolean isFree;
    SpotType spotype;
    Vechicle vehicle;

    public ParkingSpot(SpotType spotype) {
        this.spotype = spotype;
        this.isFree = true;
    }

    public void assignVechicle(Vechicle vehicle) {
        this.vehicle = vehicle;
        this.isFree = false;
    }
}

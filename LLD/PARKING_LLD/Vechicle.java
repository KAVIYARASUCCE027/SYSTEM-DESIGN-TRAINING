package LLD.PARKING_LLD;

public class Vechicle {
    String numberPlate;
    VechicleType type;

    public Vechicle(String numberPlate, VechicleType type) {
        this.numberPlate = numberPlate;
        this.type = type;
    }

    
    public VechicleType getType() {
        return type;
    }
}

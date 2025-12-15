package LLD.PARKING_LLD;

public class VechicleFactory {

    public static Vechicle createVechicle(VechicleType type, String numberPlate) {
        switch (type) {
            case TWOWHEELER:
                return new TwoWheeler(numberPlate);
            case FOURWHEELER:
                return new FourWheeler(numberPlate);
            default:
                throw new IllegalArgumentException("Invalid vehicle type");
        }
    }
}

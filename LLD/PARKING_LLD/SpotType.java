package LLD.PARKING_LLD;

public enum SpotType {
    TWO_WHEELER_SPOT,
    FOUR_WHEELER_SPOT;

    public boolean canFit(VechicleType vehicleType) {
        switch (this) {
            case TWO_WHEELER_SPOT:
                return vehicleType == VechicleType.TWOWHEELER;
            case FOUR_WHEELER_SPOT:
                return vehicleType == VechicleType.FOURWHEELER;
            default:
                return false;
        }
    }
}

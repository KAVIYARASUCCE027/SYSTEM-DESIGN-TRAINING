package LLD.SPLIT_WISE.EXPENSE.SPLIT;

public class Split {

    private final String userId;
    private double value; // amount or percentage based on strategy

    public Split(String userId, double value) {
        this.userId = userId;
        this.value = value;
    }

    public String getUserId() {
        return userId;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }
}

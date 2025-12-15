package LLD.PATTERN.DECORATOR_PATTERN;

public class BasePizza implements Pizza {

    @Override
    public String getDescription() {
        return "Margherita Pizza";
    }

    @Override
    public double getCost() {
        return 150.0; 
    }
}

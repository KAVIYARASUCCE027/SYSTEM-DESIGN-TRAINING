package LLD.PATTERN.DECORATOR_PATTERN;

public class PaneerTopping extends PizzaDecorator {

    public PaneerTopping(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Paneer";
    }

    @Override
    public double getCost() {
        return pizza.getCost() + 40.0;
    }
}

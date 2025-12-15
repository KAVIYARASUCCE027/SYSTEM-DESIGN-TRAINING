package LLD.PATTERN.DECORATOR_PATTERN;

public class OnionTopping extends PizzaDecorator {

    public OnionTopping(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Onion";
    }

    @Override
    public double getCost() {
        return pizza.getCost() + 20.0;
    }
}

package LLD.PATTERN.DECORATOR_PATTERN;

public class OlivesTopping extends PizzaDecorator {

    public OlivesTopping(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Olives";
    }

    @Override
    public double getCost() {
        return pizza.getCost() + 35.0;
    }
}

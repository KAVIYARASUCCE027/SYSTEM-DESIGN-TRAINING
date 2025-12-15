package LLD.PATTERN.DECORATOR_PATTERN;

public class CapsicumTopping extends PizzaDecorator {

    public CapsicumTopping(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Capsicum";
    }

    @Override
    public double getCost() {
        return pizza.getCost() + 30.0;
    }
}


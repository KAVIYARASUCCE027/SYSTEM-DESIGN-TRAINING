package LLD.PATTERN.DECORATOR_PATTERN;

public class SauceTopping extends PizzaDecorator {

    public SauceTopping(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Extra Sauce";
    }

    @Override
    public double getCost() {
        return pizza.getCost() + 15.0;
    }
}

package LLD.PATTERN.DECORATOR_PATTERN;

public abstract class PizzaDecorator implements Pizza {

    protected Pizza pizza;  

    public PizzaDecorator(Pizza pizza) {         // this deecorator class has a state of pizza ,if it is decorated by paneer -> while capsicum use p , the p is decorated with paneer , like this for other toppings
        this.pizza = pizza;
    }

    @Override
    public String getDescription() {
        return pizza.getDescription();
    }

    @Override
    public double getCost() {
        return pizza.getCost();
    }
}

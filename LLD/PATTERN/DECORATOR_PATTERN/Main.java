package LLD.PATTERN.DECORATOR_PATTERN;

public class Main {
    public static void main(String[] args) {

        Pizza pizza = new BasePizza();

        pizza = new PaneerTopping(pizza);
        pizza = new CapsicumTopping(pizza);
        pizza = new OnionTopping(pizza);
        pizza = new CheeseTopping(pizza);

        System.out.println("Your Pizza: " + pizza.getDescription());
        System.out.println("Total Cost: ₹" + pizza.getCost());
    }
}


package LLD.PATTERN.FACTORY_DESIGN_PATTERN;

public class Main {
    public static void main(String[] args){
        CarFactory cf=new CarFactory();            //PREFERRED WAY , if Class factory is chaged it type this does leads to error
        cf.getCar("BMW").drive();


        Car car1=CarFactory.getCar("BMW");   // this method's carfactory should be static and we need to repeat the line -> Car car1=CarFactory.getCar(" ");
        car1.drive();

        Car car2=CarFactory.getCar("Audi");
        car2.drive();
    }
}

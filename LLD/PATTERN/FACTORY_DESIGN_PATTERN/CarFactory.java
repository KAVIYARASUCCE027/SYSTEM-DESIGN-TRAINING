package LLD.PATTERN.FACTORY_DESIGN_PATTERN;

public class CarFactory {
    public static Car getCar(String carType){
        if(carType.equalsIgnoreCase("BMW")){
            return new BMW();
        }
        if(carType.equalsIgnoreCase("Audi")){
            return new Audi();
        }
        return null;
    }
    
    
}

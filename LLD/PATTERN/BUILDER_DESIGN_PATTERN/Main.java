package LLD.PATTERN.BUILDER_DESIGN_PATTERN;


public class Main {
    public static void main(String[] args) {
        Computer myComputer = new Computer.Builder()
                .setCPU("Intel i5")
                .setRAM("16GB")
                .setStorage("512GB SSD")
                .build();

        System.out.println(myComputer);
    }
}

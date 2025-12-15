package LLD.PATTERN.COMMAND_PATTERN.GOOD_CODE;

public class Main {
    public static void main(String[] args) {

        Light light = new Light();
        Fan fan = new Fan();

        RemoteControl remote = new RemoteControl();

        Command lightOn = new LightOnCommand(light);
        Command lightOff = new LightOffCommand(light);

        Command fanOn = new FanOnCommand(fan);
        Command fanOff = new FanOffCommand(fan);

        remote.setCommand(lightOn);
        remote.pressButton();

        System.out.println("UNDO:");
        remote.pressUndo();

        System.out.println("REDO:");
        remote.pressRedo();

        
        remote.setCommand(fanOn);
        remote.pressButton();

        System.out.println("UNDO:");
        remote.pressUndo();

        System.out.println("REDO:");
        remote.pressRedo();
    }
}



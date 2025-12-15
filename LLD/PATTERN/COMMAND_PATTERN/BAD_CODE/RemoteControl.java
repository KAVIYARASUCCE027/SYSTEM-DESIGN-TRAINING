package LLD.PATTERN.COMMAND_PATTERN.BAD_CODE;

public class RemoteControl {

    private Television tv; // tightly coupled

    public RemoteControl(Television tv) {
        this.tv = tv;
    }

    public void pressOnButton() {
        tv.turnOn();  // direct call
    }

    public void pressOffButton() {
        tv.turnOff();  // direct call
    }

    public void pressVolumeUpButton() {
        tv.increaseVolume(); // direct call
    }
}


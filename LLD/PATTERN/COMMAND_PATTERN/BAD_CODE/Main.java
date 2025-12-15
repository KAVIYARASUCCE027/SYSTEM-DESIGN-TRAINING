package LLD.PATTERN.COMMAND_PATTERN.BAD_CODE;

public class Main {
    public static void main(String[] args) {

        Television tv = new Television();
        RemoteControl remote = new RemoteControl(tv);

        remote.pressOnButton();      // TV is ON
        remote.pressVolumeUpButton();// Volume Increased
        remote.pressOffButton();     // TV is OFF
    }
}
 

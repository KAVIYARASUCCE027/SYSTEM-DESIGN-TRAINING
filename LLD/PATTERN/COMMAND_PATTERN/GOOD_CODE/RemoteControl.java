package LLD.PATTERN.COMMAND_PATTERN.GOOD_CODE;

public class RemoteControl {

    private Command currentCommand;
    private Command lastCommand; // only last command stored
    private Command redoCommand; 

    public void setCommand(Command command) {
        this.currentCommand = command;
    }

    public void pressButton() {
        currentCommand.execute();
        lastCommand = currentCommand;
    }

    public void pressUndo() {
        if (lastCommand != null) {
            lastCommand.undo();
            lastCommand = null;
        } else {
            System.out.println("Nothing to undo!");
        }
    }
     public void pressRedo() {
        if (redoCommand != null) {
            redoCommand.execute();
            lastCommand = redoCommand; // redo becomes last action
            redoCommand = null;
        } else {
            System.out.println("Nothing to redo!");
        }
    }
}

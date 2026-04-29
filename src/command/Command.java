package src.command;

public interface Command {
    // Commands of the interface.
    public void execute();

    public void undo();
}

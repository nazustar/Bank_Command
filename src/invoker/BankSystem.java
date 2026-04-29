package src.invoker;

import java.util.Stack;

import src.command.Command;

public class BankSystem {

    // Invoker.
    // It is responsible for executing the command, but it doesn't know how the command is implemented.

    Command command;

    // History stack, for restore.
    private Stack<Command> history = new Stack<>();

    public void setCommand(Command command){
        this.command = command;
    }

    public void executeCommand(){
        command.execute();
        // Save history for undo later.
        history.push(command);
    }

    // Use of the stack for restore.
    public void undoCommand(){
        if(!history.isEmpty()){
            Command last = history.pop();
            last.undo();
        } else {
            System.out.println("No hay comandos para deshacer.");
        }
    }
}

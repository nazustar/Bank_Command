package src.concretecommands;

import src.command.Command;
import src.receiver.BankAccount;

public class TransferCommand implements Command {

    private BankAccount account;
    private BankAccount destination;

    private int amount;

    public TransferCommand (BankAccount account, BankAccount destination, int amount){
        this.account = account;
        this.destination = destination;
        this.amount = amount;
    }

    @Override
    public void execute() {
        account.transfer(destination, amount);
    }

    @Override
    public void undo() {
        destination.transfer(account, amount);
    }

}

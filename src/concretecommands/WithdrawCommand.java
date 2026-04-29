package src.concretecommands;

import src.command.Command;
import src.receiver.BankAccount;

public class WithdrawCommand implements Command {

    BankAccount account;
    int amount;


    public WithdrawCommand (BankAccount account, int amount){
        this.account = account;
        this.amount = amount;
    }

    @Override
    public void execute() {
        account.withdraw(amount);
    }

    @Override
    public void undo() {
        account.deposit(amount);
    }

}
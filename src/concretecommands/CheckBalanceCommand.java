package src.concretecommands;

import src.command.Command;
import src.receiver.BankAccount;

public class CheckBalanceCommand implements Command {

    private BankAccount account;

    public CheckBalanceCommand (BankAccount account){
        this.account = account;
    }

    @Override
    public void execute() {
        account.checkBalance();
    }

    @Override
    public void undo() {
        System.out.println("No se puede deshacer la consulta de saldo.");
    }
}

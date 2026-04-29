package src;

import src.concretecommands.*;
import src.invoker.BankSystem;
import src.receiver.BankAccount;

public class Client {
    public static void main(String[] args) {

        // Account.
        BankAccount bank = new BankAccount();
        BankAccount cuentaDestino = new BankAccount();

        // Invoker.
        BankSystem bankSystem = new BankSystem();

        // Commands.
        DepositCommand depositCommand = new DepositCommand(bank, 100000);
        WithdrawCommand withdrawCommand = new WithdrawCommand(bank, 50000);
        CheckBalanceCommand checkBalanceCommand = new CheckBalanceCommand(bank);
        TransferCommand transferCommand = new TransferCommand(bank, cuentaDestino, 20000);

        System.out.println("---SISTEMA BANCARIO---");

        bankSystem.setCommand(checkBalanceCommand);
        bankSystem.executeCommand();

        bankSystem.setCommand(depositCommand);
        bankSystem.executeCommand();

        bankSystem.setCommand(checkBalanceCommand);
        bankSystem.executeCommand();

        bankSystem.setCommand(transferCommand);
        bankSystem.executeCommand();

        bankSystem.setCommand(checkBalanceCommand);
        bankSystem.executeCommand();

        bankSystem.setCommand(withdrawCommand);
        bankSystem.executeCommand();

        // Use undo of withdraw command.
        System.out.println("\n---PRUEBA PARA DESHACER--");
        bankSystem.undoCommand();

        bankSystem.setCommand(checkBalanceCommand);
        bankSystem.executeCommand();
    }
}
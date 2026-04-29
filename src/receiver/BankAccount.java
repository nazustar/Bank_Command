package src.receiver;

public class BankAccount {
    // Reciever.
    // This class contains the bussiness logic.

    private int balance = 500000;

    public void deposit(int amount){
        balance += amount;
        System.out.println("Depositado: " + amount);
    }

    public void withdraw(int amount){
        if(balance >= amount){
            balance -= amount;
            System.out.println("Retirado: " + amount);
        } else {
            System.out.println("Saldo insuficiente para retirar " + amount);
        }
    }

    public void transfer(BankAccount destine, int amount){
        if(balance >= amount){
            this.balance -= amount;
            destine.balance += amount;
            System.out.println("Transferido: " + amount);
        } else {
            System.out.println("Saldo insuficiente para transferir " + amount);
        }
    }

    public void checkBalance(){
        System.out.println("Saldo actual: " + balance);
    }

}
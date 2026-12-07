package rmi;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;

public class RemoteImplementation extends UnicastRemoteObject
        implements RemoteInterface {

    private final String accountNumber = "10001";
    private final String accountHolder = "Ambrose";

    private double balance = 10000.00;

    private final List<String> transactions = new ArrayList<>();

    public RemoteImplementation() throws RemoteException {
        super();

        transactions.add("Account opened with KSh 10,000.00");

        System.out.println("Banking service initialized.");
        System.out.println("Account holder: " + accountHolder);
    }

    @Override
    public synchronized String checkBalance(String accountNumber)
            throws RemoteException {

        System.out.println("Client requested account balance.");

        if (!this.accountNumber.equals(accountNumber)) {
            return "Account not found.";
        }

        return String.format(
                "Account Holder: %s%nAccount Number: %s%nAvailable Balance: KSh %.2f",
                accountHolder, this.accountNumber, balance
        );
    }

    @Override
    public synchronized String deposit(String accountNumber, double amount)
            throws RemoteException {

        System.out.println("Client requested a deposit.");

        if (!this.accountNumber.equals(accountNumber)) {
            return "Account not found.";
        }

        if (!Double.isFinite(amount) || amount <= 0) {
            return "Invalid deposit amount.";
        }

        balance += amount;

        String transaction = String.format(
                "Deposited KSh %.2f | Balance: KSh %.2f",
                amount, balance
        );

        transactions.add(transaction);

        System.out.println(transaction);

        return "Deposit successful!\n" + transaction;
    }

    @Override
    public synchronized String withdraw(String accountNumber, double amount)
            throws RemoteException {

        System.out.println("Client requested a withdrawal.");

        if (!this.accountNumber.equals(accountNumber)) {
            return "Account not found.";
        }

        if (!Double.isFinite(amount) || amount <= 0) {
            return "Invalid withdrawal amount.";
        }

        if (amount > balance) {
            return "Insufficient funds.";
        }

        balance -= amount;

        String transaction = String.format(
                "Withdrew KSh %.2f | Balance: KSh %.2f",
                amount, balance
        );

        transactions.add(transaction);

        System.out.println(transaction);

        return "Withdrawal successful!\n" + transaction;
    }

    @Override
    public synchronized String miniStatement(String accountNumber)
            throws RemoteException {

        System.out.println("Client requested a mini statement.");

        if (!this.accountNumber.equals(accountNumber)) {
            return "Account not found.";
        }

        StringBuilder statement = new StringBuilder();

        statement.append("MINI STATEMENT\n");
        statement.append("Account Holder: ").append(accountHolder).append("\n");
        statement.append("Account Number: ").append(this.accountNumber).append("\n\n");

        int start = Math.max(0, transactions.size() - 5);

        for (int i = start; i < transactions.size(); i++) {
            statement.append(transactions.get(i)).append("\n");
        }

        statement.append(String.format(
                "\nCurrent Balance: KSh %.2f", balance
        ));

        return statement.toString();
    }
}
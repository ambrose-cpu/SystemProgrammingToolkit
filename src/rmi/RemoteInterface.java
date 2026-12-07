package rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface RemoteInterface extends Remote {

    String checkBalance(String accountNumber) throws RemoteException;

    String deposit(String accountNumber, double amount) throws RemoteException;

    String withdraw(String accountNumber, double amount) throws RemoteException;

    String miniStatement(String accountNumber) throws RemoteException;

}
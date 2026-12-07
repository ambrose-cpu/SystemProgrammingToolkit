package rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIServer {

    public static void main(String[] args) {

        try {
            // Create the remote banking service
            RemoteImplementation implementation =
                    new RemoteImplementation();

            // Start the RMI registry on port 1099
            Registry registry = LocateRegistry.createRegistry(1099);

            // Register the banking service
            registry.rebind("BankingService", implementation);

            System.out.println("==================================");
            System.out.println("     RMI BANKING SERVER");
            System.out.println("==================================");
            System.out.println("Server started successfully.");
            System.out.println("Registry port: 1099");
            System.out.println("Service name: BankingService");
            System.out.println("Waiting for client requests...");

        } catch (Exception e) {
            System.out.println("Server error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
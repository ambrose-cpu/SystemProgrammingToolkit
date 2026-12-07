package ui;

import rmi.RemoteInterface;

import javax.swing.*;
import java.awt.*;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIClientWindow extends JFrame {

    private RemoteInterface remote;

    private JTextField hostField;
    private JTextField accountField;
    private JTextField amountField;

    private JTextArea responseArea;
    private JLabel statusLabel;

    private JButton connectButton;
    private JButton balanceButton;
    private JButton depositButton;
    private JButton withdrawButton;
    private JButton statementButton;

    public RMIClientWindow() {

        setTitle("RMI Banking - Client");
        setSize(750, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel heading = new JLabel("RMI BANKING CLIENT");
        heading.setFont(new Font("Arial", Font.BOLD, 22));

        statusLabel = new JLabel("Status: Not connected");
        statusLabel.setForeground(Color.RED);

        JPanel topPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        topPanel.add(heading);
        topPanel.add(statusLabel);

        // Connection panel
        hostField = new JTextField("localhost");
        connectButton = new JButton("Connect to Server");

        JPanel connectionPanel = new JPanel(new BorderLayout(5, 5));
        connectionPanel.setBorder(
                BorderFactory.createTitledBorder("Server Connection")
        );

        connectionPanel.add(new JLabel("Server Host:"), BorderLayout.WEST);
        connectionPanel.add(hostField, BorderLayout.CENTER);
        connectionPanel.add(connectButton, BorderLayout.EAST);

        // Account details
        accountField = new JTextField("10001");
        amountField = new JTextField();

        JPanel accountPanel = new JPanel(new GridLayout(2, 2, 10, 10));

        accountPanel.setBorder(
                BorderFactory.createTitledBorder("Account Details")
        );

        accountPanel.add(new JLabel("Account Number:"));
        accountPanel.add(accountField);

        accountPanel.add(new JLabel("Amount (KSh):"));
        accountPanel.add(amountField);

        // Banking operations
        balanceButton = new JButton("Check Balance");
        depositButton = new JButton("Deposit Money");
        withdrawButton = new JButton("Withdraw Money");
        statementButton = new JButton("Mini Statement");

        JPanel operationsPanel = new JPanel(new GridLayout(2, 2, 10, 10));

        operationsPanel.setBorder(
                BorderFactory.createTitledBorder("Banking Operations")
        );

        operationsPanel.add(balanceButton);
        operationsPanel.add(depositButton);
        operationsPanel.add(withdrawButton);
        operationsPanel.add(statementButton);

        // Response area
        responseArea = new JTextArea();
        responseArea.setEditable(false);
        responseArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane responseScroll = new JScrollPane(responseArea);

        responseScroll.setBorder(
                BorderFactory.createTitledBorder("Server Response")
        );

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));

        centerPanel.add(connectionPanel, BorderLayout.NORTH);
        centerPanel.add(accountPanel, BorderLayout.CENTER);
        centerPanel.add(operationsPanel, BorderLayout.SOUTH);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(responseScroll, BorderLayout.SOUTH);

        add(mainPanel);

        // Button actions
        connectButton.addActionListener(e -> connectToServer());

        balanceButton.addActionListener(e -> checkBalance());

        depositButton.addActionListener(e -> depositMoney());

        withdrawButton.addActionListener(e -> withdrawMoney());

        statementButton.addActionListener(e -> miniStatement());

        setOperationButtonsEnabled(false);
    }

    private void connectToServer() {

        try {

            String host = hostField.getText().trim();

            if (host.isEmpty()) {
                showMessage("Enter the server host.");
                return;
            }

            Registry registry =
                    LocateRegistry.getRegistry(host, 1099);

            remote = (RemoteInterface) registry.lookup("BankingService");

            statusLabel.setText("Status: Connected to " + host);
            statusLabel.setForeground(Color.GREEN.darker());

            setOperationButtonsEnabled(true);

            responseArea.append(
                    "Connected to RMI Banking Server successfully.\n\n"
            );

        } catch (Exception ex) {

            remote = null;

            statusLabel.setText("Status: Connection failed");
            statusLabel.setForeground(Color.RED);

            setOperationButtonsEnabled(false);

            showMessage("Connection failed: " + ex.getMessage());
        }
    }

    private void checkBalance() {

        executeRequest(() ->
                remote.checkBalance(getAccountNumber())
        );
    }

    private void depositMoney() {

        try {

            double amount = getAmount();

            executeRequest(() ->
                    remote.deposit(getAccountNumber(), amount)
            );

        } catch (Exception ex) {

            showMessage(ex.getMessage());
        }
    }

    private void withdrawMoney() {

        try {

            double amount = getAmount();

            executeRequest(() ->
                    remote.withdraw(getAccountNumber(), amount)
            );

        } catch (Exception ex) {

            showMessage(ex.getMessage());
        }
    }

    private void miniStatement() {

        executeRequest(() ->
                remote.miniStatement(getAccountNumber())
        );
    }

    private String getAccountNumber() {

        String account = accountField.getText().trim();

        if (account.isEmpty()) {
            throw new IllegalArgumentException(
                    "Enter an account number."
            );
        }

        return account;
    }

    private double getAmount() {

        String value = amountField.getText().trim();

        if (value.isEmpty()) {
            throw new IllegalArgumentException(
                    "Enter an amount first."
            );
        }

        double amount = Double.parseDouble(value);

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                    "Enter a valid positive amount."
            );
        }

        return amount;
    }

    private void executeRequest(RemoteRequest request) {

        if (remote == null) {
            showMessage("Connect to the server first.");
            return;
        }

        try {

            String response = request.execute();

            responseArea.append("Server Response:\n");
            responseArea.append(response + "\n");
            responseArea.append("------------------------------\n");

        } catch (Exception ex) {

            remote = null;

            statusLabel.setText("Status: Connection lost");
            statusLabel.setForeground(Color.RED);

            setOperationButtonsEnabled(false);

            showMessage("Request failed: " + ex.getMessage());
        }
    }

    private void setOperationButtonsEnabled(boolean enabled) {

        balanceButton.setEnabled(enabled);
        depositButton.setEnabled(enabled);
        withdrawButton.setEnabled(enabled);
        statementButton.setEnabled(enabled);
    }

    private void showMessage(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "RMI Banking",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    @FunctionalInterface
    private interface RemoteRequest {
        String execute() throws Exception;
    }
}
package ui;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ProcessManagement extends JFrame {

    private JTextArea processArea;
    private JTextField commandField;

    public ProcessManagement() {

        setTitle("Process Management");
        setSize(900, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel(
            "PROCESS MANAGEMENT",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 22));

        processArea = new JTextArea();
        processArea.setEditable(false);
        processArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(processArea);

        // Command input
        JPanel commandPanel = new JPanel(new BorderLayout(10, 10));

        commandField = new JTextField();
        commandField.setToolTipText("Enter a program command");

        JButton startButton = new JButton("Start Process");

        startButton.addActionListener(e -> startProcess());

        commandPanel.add(commandField, BorderLayout.CENTER);
        commandPanel.add(startButton, BorderLayout.EAST);

        // Bottom buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton refreshButton = new JButton("Refresh");
        JButton terminateButton = new JButton("Terminate Selected");

        refreshButton.addActionListener(e -> loadProcesses());
        terminateButton.addActionListener(e -> terminateProcess());

        buttonPanel.add(refreshButton);
        buttonPanel.add(terminateButton);

        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
        bottomPanel.add(commandPanel, BorderLayout.NORTH);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        panel.add(title, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        add(panel);

        loadProcesses();
    }

    // Display running processes
    private void loadProcesses() {

        processArea.setText("");

        try {

            Process process = new ProcessBuilder(
                "ps", "-eo", "pid,comm,%cpu,%mem"
            ).start();

            BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getInputStream())
            );

            String line;

            while ((line = reader.readLine()) != null) {
                processArea.append(line + "\n");
            }

            process.waitFor();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Error loading processes: " + e.getMessage()
            );
        }
    }

    // Start a new process
    private void startProcess() {

        String command = commandField.getText().trim();

        if (command.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter a command first.");
            return;
        }

        try {

            String[] parts = command.split("\\s+");

            new ProcessBuilder(parts).start();

            JOptionPane.showMessageDialog(
                this,
                "Process started successfully!"
            );

            commandField.setText("");
            loadProcesses();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Could not start process: " + e.getMessage()
            );
        }
    }

    // Terminate selected process
    private void terminateProcess() {

        String selectedText = processArea.getSelectedText();

        if (selectedText == null || selectedText.trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Select a process line first."
            );
            return;
        }

        try {

            String firstLine = selectedText.split("\\n")[0].trim();
            String pidText = firstLine.split("\\s+")[0];

            long pid = Long.parseLong(pidText);

            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to terminate process " + pid + "?",
                "Confirm Termination",
                JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {

                boolean terminated = ProcessHandle.of(pid)
                    .map(ProcessHandle::destroy)
                    .orElse(false);

                JOptionPane.showMessageDialog(
                    this,
                    terminated
                        ? "Termination signal sent."
                        : "Process could not be terminated."
                );

                loadProcesses();
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Error terminating process: " + e.getMessage()
            );
        }
    }
}
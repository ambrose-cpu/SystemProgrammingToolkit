package ui;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;

public class RMIServerWindow extends JFrame {

    private JTextArea logArea;
    private JLabel statusLabel;

    private Process serverProcess;

    private JButton startButton;
    private JButton stopButton;

    public RMIServerWindow() {

        setTitle("RMI Banking - Server");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel heading = new JLabel("RMI BANKING SERVER");
        heading.setFont(new Font("Arial", Font.BOLD, 22));

        statusLabel = new JLabel("Server Status: STOPPED");
        statusLabel.setForeground(Color.RED);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(heading, BorderLayout.NORTH);
        topPanel.add(statusLabel, BorderLayout.SOUTH);

        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(logArea);

        startButton = new JButton("Start Server");
        stopButton = new JButton("Stop Server");

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(startButton);
        buttonPanel.add(stopButton);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        startButton.addActionListener(e -> startServer());
        stopButton.addActionListener(e -> stopServer());

        stopButton.setEnabled(false);

        appendLog("RMI Server Management initialized.");
        appendLog("Port: 1099");
    }

    private void startServer() {

        try {

            if (serverProcess != null && serverProcess.isAlive()) {
                appendLog("Server is already running.");
                return;
            }

            String javaPath = System.getProperty("java.home")
                    + File.separator + "bin"
                    + File.separator + "java";

            String classPath = System.getProperty("java.class.path");

            ProcessBuilder builder = new ProcessBuilder(
                    javaPath,
                    "-cp",
                    classPath,
                    "rmi.RMIServer"
            );

            builder.redirectErrorStream(true);

            serverProcess = builder.start();

            statusLabel.setText("Server Status: STARTING");
            statusLabel.setForeground(Color.ORANGE);

            startButton.setEnabled(false);
            stopButton.setEnabled(true);

            appendLog("Starting RMI server...");

            Process currentProcess = serverProcess;

            Thread readerThread = new Thread(() -> {

                try (BufferedReader reader = new BufferedReader(
                        new InputStreamReader(
                                currentProcess.getInputStream()))) {

                    String line;

                    while ((line = reader.readLine()) != null) {

                        String message = line;

                        SwingUtilities.invokeLater(() -> {

                            appendLog(message);

                            if (message.contains("Server started successfully")) {
                                statusLabel.setText("Server Status: RUNNING");
                                statusLabel.setForeground(Color.GREEN.darker());
                            }
                        });
                    }

                } catch (Exception ex) {

                    SwingUtilities.invokeLater(() ->
                            appendLog("Log error: " + ex.getMessage()));
                }

                SwingUtilities.invokeLater(() -> {

                    if (serverProcess == currentProcess) {
                        serverProcess = null;
                        statusLabel.setText("Server Status: STOPPED");
                        statusLabel.setForeground(Color.RED);
                        startButton.setEnabled(true);
                        stopButton.setEnabled(false);
                    }
                });

            });

            readerThread.setDaemon(true);
            readerThread.start();

        } catch (Exception ex) {

            appendLog("Server error: " + ex.getMessage());

            statusLabel.setText("Server Status: ERROR");
            statusLabel.setForeground(Color.RED);

            startButton.setEnabled(true);
            stopButton.setEnabled(false);
        }
    }

    private void stopServer() {

        try {

            if (serverProcess != null && serverProcess.isAlive()) {

                serverProcess.destroy();

                if (!serverProcess.waitFor(
                        2, java.util.concurrent.TimeUnit.SECONDS)) {

                    serverProcess.destroyForcibly();
                }

                appendLog("RMI server stopped.");

            } else {

                appendLog("No running server found.");
            }

        } catch (Exception ex) {

            appendLog("Stop error: " + ex.getMessage());
        }
    }

    private void appendLog(String message) {

        logArea.append(message + "\n");

        logArea.setCaretPosition(
                logArea.getDocument().getLength()
        );
    }
}
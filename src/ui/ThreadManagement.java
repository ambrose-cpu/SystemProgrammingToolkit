package ui;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ThreadManagement extends JFrame {

    private JTextArea outputArea;
    private ArrayList<Thread> threads;

    public ThreadManagement() {

        threads = new ArrayList<>();

        setTitle("Thread Management");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel(
            "THREAD MANAGEMENT",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 22));

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(outputArea);

        JButton createButton = new JButton("Create Thread");
        JButton startButton = new JButton("Start Thread");
        JButton refreshButton = new JButton("Refresh");

        createButton.addActionListener(e -> createThread());
        startButton.addActionListener(e -> startThread());
        refreshButton.addActionListener(e -> refreshThreads());

        JPanel buttonPanel = new JPanel(new FlowLayout());

        buttonPanel.add(createButton);
        buttonPanel.add(startButton);
        buttonPanel.add(refreshButton);

        panel.add(title, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        add(panel);

        refreshThreads();
    }

    // Create a new thread
    private void createThread() {

        Thread newThread = new Thread(() -> {

            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        }, "Worker-" + (threads.size() + 1));

        threads.add(newThread);

        refreshThreads();

        JOptionPane.showMessageDialog(
            this,
            "Thread created successfully!"
        );
    }

    // Start a selected thread
    private void startThread() {

        String selected = JOptionPane.showInputDialog(
            this,
            "Enter the thread number to start:"
        );

        if (selected == null) return;

        try {

            int index = Integer.parseInt(selected) - 1;

            if (index < 0 || index >= threads.size()) {
                JOptionPane.showMessageDialog(this, "Invalid thread number.");
                return;
            }

            Thread thread = threads.get(index);

            if (thread.getState() == Thread.State.NEW) {

                thread.start();

                JOptionPane.showMessageDialog(
                    this,
                    "Thread started successfully!"
                );

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "This thread has already been started."
                );
            }

            refreshThreads();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter a valid number."
            );
        }
    }

    // Display thread information
    private void refreshThreads() {

        outputArea.setText(
            "THREAD INFORMATION\n" +
            "===================\n\n"
        );

        if (threads.isEmpty()) {
            outputArea.append("No threads created yet.\n");
            return;
        }

        for (int i = 0; i < threads.size(); i++) {

            Thread thread = threads.get(i);

            outputArea.append(
                "Thread Number: " + (i + 1) + "\n" +
                "Name: " + thread.getName() + "\n" +
                "ID: " + thread.getId() + "\n" +
                "Status: " + thread.getState() + "\n" +
                "Alive: " + thread.isAlive() + "\n\n"
            );
        }
    }
}
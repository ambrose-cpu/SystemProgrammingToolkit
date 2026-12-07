package ui;

import javax.swing.*;
import java.awt.*;

public class MemoryManagement extends JFrame {

    private JLabel totalMemoryLabel;
    private JLabel freeMemoryLabel;
    private JLabel usedMemoryLabel;
    private JLabel maxMemoryLabel;

    public MemoryManagement() {

        setTitle("Memory Management");
        setSize(800, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel title = new JLabel(
            "MEMORY MANAGEMENT",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 24));

        JPanel memoryPanel = new JPanel(new GridLayout(4, 1, 10, 15));

        totalMemoryLabel = new JLabel();
        freeMemoryLabel = new JLabel();
        usedMemoryLabel = new JLabel();
        maxMemoryLabel = new JLabel();

        memoryPanel.add(totalMemoryLabel);
        memoryPanel.add(freeMemoryLabel);
        memoryPanel.add(usedMemoryLabel);
        memoryPanel.add(maxMemoryLabel);

        JButton refreshButton = new JButton("Refresh");
        JButton garbageButton = new JButton("Run Garbage Collection");

        refreshButton.addActionListener(e -> updateMemory());

        garbageButton.addActionListener(e -> {
            System.gc();
            updateMemory();

            JOptionPane.showMessageDialog(
                this,
                "Garbage collection requested successfully!"
            );
        });

        JPanel buttonPanel = new JPanel(new FlowLayout());

        buttonPanel.add(refreshButton);
        buttonPanel.add(garbageButton);

        panel.add(title, BorderLayout.NORTH);
        panel.add(memoryPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        add(panel);

        updateMemory();
    }

    private void updateMemory() {

        Runtime runtime = Runtime.getRuntime();

        long totalMemory = runtime.totalMemory();
        long freeMemory = runtime.freeMemory();
        long usedMemory = totalMemory - freeMemory;
        long maxMemory = runtime.maxMemory();

        totalMemoryLabel.setText(
            "Total Memory: " + formatMemory(totalMemory)
        );

        freeMemoryLabel.setText(
            "Free Memory: " + formatMemory(freeMemory)
        );

        usedMemoryLabel.setText(
            "Used Memory: " + formatMemory(usedMemory)
        );

        maxMemoryLabel.setText(
            "Maximum Memory: " + formatMemory(maxMemory)
        );
    }

    private String formatMemory(long memory) {

        return String.format(
            "%.2f MB",
            memory / (1024.0 * 1024.0)
        );
    }
}
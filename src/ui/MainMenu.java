
package ui;



import javax.swing.*;
import java.awt.*;

public class MainMenu extends JFrame {

    public MainMenu() {

        setTitle("System Programming Toolkit");
        setSize(800, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 30));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 25, 40, 25));
        panel.setBackground(Color.WHITE);

        JLabel title = new JLabel(
            "SYSTEM PROGRAMMING TOOLKIT",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(title, BorderLayout.NORTH);

        JPanel menuPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 10, 5)
        );
        menuPanel.setBackground(Color.WHITE);

        JButton processButton = new JButton("Process");
        JButton threadButton = new JButton("Threads");
        JButton fileButton = new JButton("Files");
        JButton memoryButton = new JButton("Memory");
        JButton rmiButton = new JButton("RMI");

        JButton[] buttons = {
            processButton,
            threadButton,
            fileButton,
            memoryButton,
            rmiButton
        };

        for (JButton button : buttons) {
            button.setFont(new Font("Arial", Font.PLAIN, 11));
            button.setPreferredSize(new Dimension(100, 28));
            button.setMargin(new Insets(2, 5, 2, 5));
            button.setFocusPainted(false);
        }

        menuPanel.add(processButton);
        menuPanel.add(threadButton);
        menuPanel.add(fileButton);
        menuPanel.add(memoryButton);
        menuPanel.add(rmiButton);

        panel.add(menuPanel, BorderLayout.CENTER);
        add(panel);

        // Button actions
        processButton.addActionListener(e ->
            new ProcessManagement().setVisible(true)
        );

        threadButton.addActionListener(e ->
            new ThreadManagement().setVisible(true)
        );

        fileButton.addActionListener(e ->
            new FileManagement().setVisible(true)
        );

        memoryButton.addActionListener(e ->
            new MemoryManagement().setVisible(true)
        );

        rmiButton.addActionListener(e ->
            new RMIManagement().setVisible(true)
        );
    }
}
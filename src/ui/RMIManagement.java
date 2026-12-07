package ui;

import javax.swing.*;
import java.awt.*;

public class RMIManagement extends JFrame {

    private JButton serverButton;
    private JButton clientButton;

    public RMIManagement() {

        setTitle("RMI Management");
        setSize(550, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        JLabel heading = new JLabel(
                "REMOTE METHOD INVOCATION (RMI)",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel description = new JLabel(
                "Java RMI Banking Simulation",
                SwingConstants.CENTER
        );

        JPanel headingPanel = new JPanel(new GridLayout(2, 1, 5, 5));

        headingPanel.add(heading);
        headingPanel.add(description);

        serverButton = new JButton("Open RMI Server");
        clientButton = new JButton("Open RMI Client");

        JPanel buttonPanel = new JPanel(new GridLayout(2, 1, 15, 15));

        buttonPanel.add(serverButton);
        buttonPanel.add(clientButton);

        mainPanel.add(headingPanel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        add(mainPanel);

        serverButton.addActionListener(e -> {
            RMIServerWindow window = new RMIServerWindow();
            window.setVisible(true);
        });

        clientButton.addActionListener(e -> {
            RMIClientWindow window = new RMIClientWindow();
            window.setVisible(true);
        });
    }
}

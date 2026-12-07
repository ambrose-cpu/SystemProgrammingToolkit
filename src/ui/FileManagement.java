package ui;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

public class FileManagement extends JFrame {

    private JTextArea fileArea;
    private JTextField pathField;

    // Special Trash folder inside the user's home directory
    private static final Path TRASH_DIRECTORY =
            Path.of(System.getProperty("user.home"),
                    ".system-programming-toolkit-trash");

    public FileManagement() {

        setTitle("File Management");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel(
                "FILE MANAGEMENT",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 22));

        pathField = new JTextField();
        pathField.setToolTipText("Enter a file or directory path");

        fileArea = new JTextArea();
        fileArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(fileArea);

        // File operation buttons
        JButton createButton = new JButton("Create File");
        JButton readButton = new JButton("Read File");
        JButton writeButton = new JButton("Write File");
        JButton deleteButton = new JButton("Delete File");
        JButton listButton = new JButton("List Files");

        // Recovery buttons
        JButton trashButton = new JButton("View Trash");

        createButton.addActionListener(e -> createFile());
        readButton.addActionListener(e -> readFile());
        writeButton.addActionListener(e -> writeFile());
        deleteButton.addActionListener(e -> deleteFile());
        listButton.addActionListener(e -> listFiles());
        trashButton.addActionListener(e -> viewTrash());

        JPanel buttonPanel = new JPanel(new FlowLayout());

        buttonPanel.add(createButton);
        buttonPanel.add(readButton);
        buttonPanel.add(writeButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(listButton);
        buttonPanel.add(trashButton);

        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        topPanel.add(title, BorderLayout.NORTH);
        topPanel.add(pathField, BorderLayout.SOUTH);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        add(panel);
    }

    // Create a new file
    private void createFile() {

        String path = pathField.getText().trim();

        if (path.isEmpty()) {
            showMessage("Enter a file path first.");
            return;
        }

        try {

            File file = new File(path);

            if (file.createNewFile()) {
                showMessage("File created successfully!");
            } else {
                showMessage("File already exists.");
            }

        } catch (IOException e) {
            showMessage("Error creating file: " + e.getMessage());
        }
    }

    // Read file contents
    private void readFile() {

        String path = pathField.getText().trim();

        try {

            File file = new File(path);

            if (!file.isFile()) {
                showMessage("File does not exist.");
                return;
            }

            String content = Files.readString(file.toPath());

            fileArea.setText(content);

        } catch (IOException e) {
            showMessage("Error reading file: " + e.getMessage());
        }
    }

    // Write contents to a file
    private void writeFile() {

        String path = pathField.getText().trim();

        if (path.isEmpty()) {
            showMessage("Enter a file path first.");
            return;
        }

        try (FileWriter writer = new FileWriter(path)) {

            writer.write(fileArea.getText());

            showMessage("File saved successfully!");

        } catch (IOException e) {
            showMessage("Error writing file: " + e.getMessage());
        }
    }

    // Move a file into Trash instead of permanently deleting it
    private void deleteFile() {

        String path = pathField.getText().trim();

        if (path.isEmpty()) {
            showMessage("Enter a file path first.");
            return;
        }

        File file = new File(path);

        if (!file.isFile()) {
            showMessage("File does not exist.");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Move this file to the toolkit Trash?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        Path originalPath = file.toPath().toAbsolutePath().normalize();

        Path entryDirectory = TRASH_DIRECTORY.resolve(
                UUID.randomUUID().toString()
        );

        Path storedFile = entryDirectory.resolve("data");

        Path metadataFile = entryDirectory.resolve("original-path.txt");

        try {

            Files.createDirectories(TRASH_DIRECTORY);
            Files.createDirectories(entryDirectory);

            // Move the file into Trash
            Files.move(originalPath, storedFile);

            // Remember where the file originally came from
            Files.writeString(metadataFile, originalPath.toString());

            fileArea.setText("");

            showMessage("File moved to Trash successfully!\n"
                    + "You can restore it using View Trash.");

        } catch (IOException e) {

            // Try to return the file if saving its recovery information fails
            try {
                if (Files.exists(storedFile)
                        && !Files.exists(originalPath)) {
                    Files.move(storedFile, originalPath);
                }

                Files.deleteIfExists(metadataFile);
                Files.deleteIfExists(entryDirectory);

            } catch (IOException recoveryError) {
                showMessage("Recovery setup failed. Check the Trash folder.\n"
                        + recoveryError.getMessage());
                return;
            }

            showMessage("Error moving file to Trash: " + e.getMessage());
        }
    }

    // Display files in a directory
    private void listFiles() {

        String path = pathField.getText().trim();

        File directory = new File(path);

        if (!directory.isDirectory()) {
            showMessage("Enter a valid directory path.");
            return;
        }

        File[] files = directory.listFiles();

        fileArea.setText("FILES IN DIRECTORY:\n\n");

        if (files != null) {

            for (File file : files) {

                fileArea.append(
                        (file.isDirectory() ? "[DIR] " : "[FILE] ")
                                + file.getName() + "\n"
                );
            }
        }
    }

    // Display deleted files and recovery options
    private void viewTrash() {

        DefaultListModel<TrashItem> model = new DefaultListModel<>();

        try {

            Files.createDirectories(TRASH_DIRECTORY);

            try (var entries = Files.list(TRASH_DIRECTORY)) {

                entries.filter(Files::isDirectory).forEach(directory -> {

                    Path metadata = directory.resolve("original-path.txt");
                    Path data = directory.resolve("data");

                    try {

                        if (Files.exists(metadata) && Files.exists(data)) {

                            String originalPath = Files.readString(metadata);

                            model.addElement(
                                    new TrashItem(directory, data, originalPath)
                            );
                        }

                    } catch (IOException e) {
                        System.out.println("Could not read Trash entry: "
                                + e.getMessage());
                    }
                });
            }

        } catch (IOException e) {
            showMessage("Could not access Trash: " + e.getMessage());
            return;
        }

        JList<TrashItem> trashList = new JList<>(model);
        trashList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(trashList);
        scrollPane.setPreferredSize(new Dimension(650, 250));

        JButton restoreButton = new JButton("Restore Selected");
        JButton permanentButton = new JButton("Permanently Delete");
        JButton closeButton = new JButton("Close");

        JPanel buttons = new JPanel();

        buttons.add(restoreButton);
        buttons.add(permanentButton);
        buttons.add(closeButton);

        JPanel dialogPanel = new JPanel(new BorderLayout(10, 10));
        dialogPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        dialogPanel.add(
                new JLabel("DELETED FILES - TOOLKIT TRASH"),
                BorderLayout.NORTH
        );

        dialogPanel.add(scrollPane, BorderLayout.CENTER);
        dialogPanel.add(buttons, BorderLayout.SOUTH);

        JDialog dialog = new JDialog(this, "File Recovery", true);

        dialog.add(dialogPanel);
        dialog.pack();
        dialog.setLocationRelativeTo(this);

        // Restore selected file
        restoreButton.addActionListener(e -> {

            TrashItem selected = trashList.getSelectedValue();

            if (selected == null) {
                showMessage("Select a file to restore.");
                return;
            }

            Path originalPath = Path.of(selected.originalPath);

            try {

                if (Files.exists(originalPath)) {
                    showMessage("A file already exists at the original location.\n"
                            + "Move or rename that file before restoring.");
                    return;
                }

                Path parent = originalPath.getParent();

                if (parent != null) {
                    Files.createDirectories(parent);
                }

                Files.move(selected.storedFile, originalPath);

                Files.deleteIfExists(selected.metadataFile());
                Files.deleteIfExists(selected.entryDirectory);

                showMessage("File restored successfully!\n"
                        + originalPath);

                model.removeElement(selected);

            } catch (IOException ex) {

                showMessage("Could not restore file: " + ex.getMessage());
            }
        });

        // Permanently delete selected file
        permanentButton.addActionListener(e -> {

            TrashItem selected = trashList.getSelectedValue();

            if (selected == null) {
                showMessage("Select a file first.");
                return;
            }

            int choice = JOptionPane.showConfirmDialog(
                    dialog,
                    "Permanently delete this file?\nThis action cannot be undone.",
                    "Permanent Deletion",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {

                try {

                    Files.deleteIfExists(selected.storedFile);
                    Files.deleteIfExists(selected.metadataFile());
                    Files.deleteIfExists(selected.entryDirectory);

                    model.removeElement(selected);

                    showMessage("File permanently deleted.");

                } catch (IOException ex) {

                    showMessage("Could not permanently delete file: "
                            + ex.getMessage());
                }
            }
        });

        closeButton.addActionListener(e -> dialog.dispose());

        dialog.setVisible(true);
    }

    // Represents a deleted file
    private static class TrashItem {

        private final Path entryDirectory;
        private final Path storedFile;
        private final String originalPath;

        TrashItem(Path entryDirectory, Path storedFile, String originalPath) {
            this.entryDirectory = entryDirectory;
            this.storedFile = storedFile;
            this.originalPath = originalPath;
        }

        Path metadataFile() {
            return entryDirectory.resolve("original-path.txt");
        }

        @Override
        public String toString() {

            Path original = Path.of(originalPath);

            return original.getFileName()
                    + "  |  Originally: "
                    + originalPath;
        }
    }

    private void showMessage(String message) {

        JOptionPane.showMessageDialog(this, message);
    }
}
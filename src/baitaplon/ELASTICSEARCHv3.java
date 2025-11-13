/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baitaplon;

/**
 *
 * @author Admin
 */
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.nio.file.*;

public class ELASTICSEARCHv3 extends JFrame {
    private JTextField keywordField;
    private JTextField folderField;
    private JCheckBox wholeWordBox, caseSensitiveBox;
    private JButton searchButton, saveButton;
    private JTable resultTable;
    private DefaultTableModel tableModel;

    public ELASTICSEARCHv3() {
        setTitle("ELASTICSEARCH v3 - File Keyword Finder");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Top panel: Input fields
        JPanel topPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        topPanel.setBorder(BorderFactory.createTitledBorder("Search Configuration"));

        topPanel.add(new JLabel("Enter Keyword:"));
        keywordField = new JTextField();
        topPanel.add(keywordField);

        topPanel.add(new JLabel("Folder Path:"));
        folderField = new JTextField();
        topPanel.add(folderField);

        wholeWordBox = new JCheckBox("Match Whole Word Only");
        caseSensitiveBox = new JCheckBox("Case Sensitive");
        topPanel.add(wholeWordBox);
        topPanel.add(caseSensitiveBox);

        add(topPanel, BorderLayout.NORTH);

        // Center panel: Results table
        tableModel = new DefaultTableModel(new Object[]{"File Name", "Line Number", "Line Content"}, 0);
        resultTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(resultTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Search Results"));
        add(scrollPane, BorderLayout.CENTER);

        // Bottom panel: Buttons
        JPanel bottomPanel = new JPanel();
        searchButton = new JButton("Search Files");
        saveButton = new JButton("Save Results");
        bottomPanel.add(searchButton);
        bottomPanel.add(saveButton);
        add(bottomPanel, BorderLayout.SOUTH);

        // Button actions
        searchButton.addActionListener(e -> performSearch());
        saveButton.addActionListener(e -> saveResults());
    }

    private void performSearch() {
        tableModel.setRowCount(0); // Clear previous results

        String keyword = keywordField.getText().trim();
        String folderPath = folderField.getText().trim();
        boolean wholeWord = wholeWordBox.isSelected();
        boolean caseSensitive = caseSensitiveBox.isSelected();

        if (keyword.isEmpty() || folderPath.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in both keyword and folder path!");
            return;
        }

        File folder = new File(folderPath);
        if (!folder.exists() || !folder.isDirectory()) {
            JOptionPane.showMessageDialog(this, "Folder does not exist!");
            return;
        }

        File[] files = folder.listFiles((dir, name) -> name.toLowerCase().endsWith(".txt"));
        if (files == null || files.length == 0) {
            JOptionPane.showMessageDialog(this, "No .txt files found in this folder!");
            return;
        }

        for (File file : files) {
            try (BufferedReader reader = Files.newBufferedReader(file.toPath())) {
                String line;
                int lineNumber = 0;
                while ((line = reader.readLine()) != null) {
                    lineNumber++;
                    String text = line;
                    String key = keyword;

                    if (!caseSensitive) {
                        text = text.toLowerCase();
                        key = key.toLowerCase();
                    }

                    boolean matched = false;
                    if (wholeWord) {
                        for (String word : text.split("\\W+")) {
                            if (word.equals(key)) {
                                matched = true;
                                break;
                            }
                        }
                    } else if (text.contains(key)) {
                        matched = true;
                    }

                    if (matched) {
                        tableModel.addRow(new Object[]{file.getName(), lineNumber, line});
                    }
                }
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error reading file: " + file.getName());
            }
        }

        if (tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "No matches found.");
        } else {
            JOptionPane.showMessageDialog(this, "Search completed! " + tableModel.getRowCount() + " matches found.");
        }
    }

    private void saveResults() {
        if (tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "No results to save.");
            return;
        }

        File output = new File("ketqua.txt");
        try (BufferedWriter writer = Files.newBufferedWriter(output.toPath())) {
            writer.write(String.format("%-25s | %-10s | %s", "File Name", "Line Number", "Line Content"));
            writer.newLine();
            writer.write(new String(new char[90]).replace("\0", "-"));
            writer.newLine();

            for (int i = 0; i < tableModel.getRowCount(); i++) {
                writer.write(String.format("%-25s | %-10s | %s",
                        tableModel.getValueAt(i, 0),
                        tableModel.getValueAt(i, 1),
                        tableModel.getValueAt(i, 2)));
                writer.newLine();
            }
            JOptionPane.showMessageDialog(this, "Results saved to ketqua.txt!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving results.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ELASTICSEARCHv3().setVisible(true));
    }
}

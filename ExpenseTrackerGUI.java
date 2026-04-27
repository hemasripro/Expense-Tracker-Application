import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class ExpenseTrackerGUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Expense Tracker");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main panel with padding
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(245, 247, 250));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Title
        JLabel title = new JLabel("Expense Tracker");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        inputPanel.setBackground(new Color(245, 247, 250));

        JTextField categoryField = new JTextField();
        JTextField amountField = new JTextField();

        inputPanel.add(new JLabel("Category:"));
        inputPanel.add(categoryField);
        inputPanel.add(new JLabel("Amount:"));
        inputPanel.add(amountField);

        // Buttons
        JButton addButton = new JButton("Add");
        JButton viewButton = new JButton("View");
        JButton totalButton = new JButton("Total");

        Color btnColor = new Color(100, 149, 237);

        addButton.setBackground(btnColor);
        viewButton.setBackground(btnColor);
        totalButton.setBackground(btnColor);

        addButton.setForeground(Color.WHITE);
        viewButton.setForeground(Color.WHITE);
        totalButton.setForeground(Color.WHITE);

        // Button panel
        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(new Color(245, 247, 250));
        btnPanel.add(addButton);
        btnPanel.add(viewButton);
        btnPanel.add(totalButton);

        // Output
        JTextArea outputArea = new JTextArea(10, 30);
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scroll = new JScrollPane(outputArea);

        // ADD
        addButton.addActionListener(e -> {
            String category = categoryField.getText();
            String amount = amountField.getText();

            if (category.isEmpty() || amount.isEmpty()) {
                outputArea.setText("Enter all fields!");
                return;
            }

            try {
                Double.parseDouble(amount);

                FileWriter fw = new FileWriter("expenses.txt", true);
                fw.write(category + " - " + amount + "\n");
                fw.close();

                outputArea.setText("Expense Added!");

                categoryField.setText("");
                amountField.setText("");

            } catch (Exception ex) {
                outputArea.setText("Invalid amount!");
            }
        });

        // VIEW
        viewButton.addActionListener(e -> {
            try {
                BufferedReader br = new BufferedReader(new FileReader("expenses.txt"));
                String line;

                outputArea.setText("Expenses:\n");
                while ((line = br.readLine()) != null) {
                    outputArea.append(line + "\n");
                }

                br.close();
            } catch (Exception ex) {
                outputArea.setText("No data found.");
            }
        });

        // TOTAL
        totalButton.addActionListener(e -> {
            double total = 0;

            try {
                BufferedReader br = new BufferedReader(new FileReader("expenses.txt"));
                String line;

                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(" - ");
                    total += Double.parseDouble(parts[1]);
                }

                br.close();
                outputArea.setText("Total Expense: " + total);

            } catch (Exception ex) {
                outputArea.setText("Error!");
            }
        });

        // Add everything
        panel.add(title);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(inputPanel);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(btnPanel);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(scroll);

        frame.add(panel);
        frame.setVisible(true);
    }
}
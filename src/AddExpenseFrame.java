import java.awt.*;
import javax.swing.*;

public class AddExpenseFrame extends JFrame {

    public AddExpenseFrame() {
        setTitle("Add New Expense");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(0, 1, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Add New Expense", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel nameLabel = new JLabel("Expense Name:");
        JTextField nameField = new JTextField();

        JLabel amountLabel = new JLabel("Amount:");
        JTextField amountField = new JTextField();

        JLabel dateLabel = new JLabel("Date (yyyy-mm-dd):");
        JTextField dateField = new JTextField();

        JLabel descLabel = new JLabel("Description:");
        JTextArea descArea = new JTextArea(3, 20);
        JScrollPane descScroll = new JScrollPane(descArea);

        JButton addBtn = new JButton("Add Expense");
        addBtn.setBackground(new Color(92, 184, 92));
        addBtn.setForeground(Color.WHITE);

        addBtn.addActionListener(e -> {
            String name = nameField.getText();
            String amountStr = amountField.getText();
            String date = dateField.getText();
            String description = descArea.getText();

            if (name.isEmpty() || amountStr.isEmpty() || date.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all required fields.");
                return;
            }

            try {
                // Convert amount from String to double
                double amount = Double.parseDouble(amountStr);

                // Create Expense object and Store it in DataStore
                DataStore.expenses.add(new Expense(name, amount, date, description));

                this.dispose();
                ExpenseListFrame listFrame = new ExpenseListFrame();
                listFrame.setVisible(true);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Amount must be a number.");
            }
        });

        panel.add(title);
        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(amountLabel);
        panel.add(amountField);
        panel.add(dateLabel);
        panel.add(dateField);
        panel.add(descLabel);
        panel.add(descScroll);
        panel.add(addBtn);

        add(panel);
    }
}
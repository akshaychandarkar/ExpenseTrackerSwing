import javax.swing.*;
import java.awt.*;

public class UpdateExpenseFrame extends JFrame {

    public UpdateExpenseFrame(int index) {
        setTitle("Update Expense");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Expense expense = DataStore.expenses.get(index);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(0, 1, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Update Expense", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel nameLabel = new JLabel("Expense Name:");
        JTextField nameField = new JTextField(expense.getName());

        JLabel amountLabel = new JLabel("Amount:");
        JTextField amountField = new JTextField(String.valueOf(expense.getAmount()));

        JLabel dateLabel = new JLabel("Date (yyyy-mm-dd):");
        JTextField dateField = new JTextField(expense.getDate());

        JLabel descLabel = new JLabel("Description:");
        JTextArea descArea = new JTextArea(expense.getDescription(), 3, 20);
        JScrollPane descScroll = new JScrollPane(descArea);

        JButton updateBtn = new JButton("Update Expense");
        updateBtn.setBackground(new Color(92, 184, 92));
        updateBtn.setForeground(Color.WHITE);

        updateBtn.addActionListener(e -> {
            String name = nameField.getText();
            String amountStr = amountField.getText();
            String date = dateField.getText();
            String description = descArea.getText();

            if (name.isEmpty() || amountStr.isEmpty() || date.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all required fields.");
                return;
            }

            try {
                double amount = Double.parseDouble(amountStr);
                expense.setName(name);
                expense.setAmount(amount);
                expense.setDate(date);
                expense.setDescription(description);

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
        panel.add(updateBtn);

        add(panel);
    }
}
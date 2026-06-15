import javax.swing.*;
import java.awt.*;

public class HomeFrame extends JFrame {

    public HomeFrame(String username) {
        setTitle("Expense Tracker - Home");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Welcome to Expense Tracker, " + username, JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel navPanel = new JPanel();
        navPanel.setLayout(new FlowLayout(FlowLayout.CENTER));

        JButton addExpenseBtn = new JButton("Add Expense");
        addExpenseBtn.setBorderPainted(false);
        addExpenseBtn.setContentAreaFilled(false);
        addExpenseBtn.setForeground(new Color(92, 184, 92));

        JButton expenseListBtn = new JButton("Expense List");
        expenseListBtn.setBorderPainted(false);
        expenseListBtn.setContentAreaFilled(false);
        expenseListBtn.setForeground(new Color(92, 184, 92));

        addExpenseBtn.addActionListener(e -> {
            this.dispose();
            AddExpenseFrame addExpenseFrame = new AddExpenseFrame();
            addExpenseFrame.setVisible(true);
        });

        expenseListBtn.addActionListener(e -> {
            this.dispose();
            ExpenseListFrame expenseListFrame = new ExpenseListFrame();
            expenseListFrame.setVisible(true);
        });

        navPanel.add(addExpenseBtn);
        navPanel.add(expenseListBtn);

        JLabel description = new JLabel(
            "<html><div style='text-align:left;'>Track and manage your expenses effectively.<br>" +
            "Use the navigation links to add new expenses or view your expense history.</div></html>"
        );

        panel.add(title);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(navPanel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(description);

        add(panel);
    }
}
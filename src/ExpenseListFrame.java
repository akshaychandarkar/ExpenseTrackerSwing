import javax.swing.*;
import java.awt.*;

public class ExpenseListFrame extends JFrame {

    public ExpenseListFrame() {
        setTitle("Expense List");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Expense List", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));

        for (int i = 0; i < DataStore.expenses.size(); i++) {
            Expense exp = DataStore.expenses.get(i);
            int index = i;

            JPanel itemPanel = new JPanel();
            itemPanel.setLayout(new BorderLayout());
            itemPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
            ));

            JPanel infoPanel = new JPanel();
            infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));

            JLabel nameLabel = new JLabel(exp.getName());
            nameLabel.setForeground(new Color(92, 184, 92));
            nameLabel.setFont(new Font("Arial", Font.BOLD, 14));

            JLabel amountLabel = new JLabel("Amount: $" + String.format("%.2f", exp.getAmount()));
            JLabel dateLabel = new JLabel("Date: " + exp.getDate());
            JLabel descLabel = new JLabel("Description: " + exp.getDescription());

            infoPanel.add(nameLabel);
            infoPanel.add(amountLabel);
            infoPanel.add(dateLabel);
            infoPanel.add(descLabel);

            JPanel btnPanel = new JPanel();
            btnPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));

            JButton updateBtn = new JButton("Update");
            updateBtn.setBackground(new Color(92, 184, 92));
            updateBtn.setForeground(Color.WHITE);

            JButton deleteBtn = new JButton("Delete");
            deleteBtn.setBackground(new Color(217, 83, 79));
            deleteBtn.setForeground(Color.WHITE);

            updateBtn.addActionListener(e -> {
                this.dispose();
                UpdateExpenseFrame updateFrame = new UpdateExpenseFrame(index);
                updateFrame.setVisible(true);
            });

            deleteBtn.addActionListener(e -> {
                DataStore.expenses.remove(index);
                this.dispose();
                ExpenseListFrame listFrame = new ExpenseListFrame();
                listFrame.setVisible(true);
            });

            btnPanel.add(updateBtn);
            btnPanel.add(deleteBtn);

            itemPanel.add(infoPanel, BorderLayout.CENTER);
            itemPanel.add(btnPanel, BorderLayout.SOUTH);

            listPanel.add(itemPanel);
        }

        JScrollPane scrollPane = new JScrollPane(listPanel);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));

        JButton homeBtn = new JButton("Home");
        homeBtn.setBackground(new Color(92, 184, 92));
        homeBtn.setForeground(Color.WHITE);

        homeBtn.addActionListener(e -> {
            this.dispose();
            HomeFrame homeFrame = new HomeFrame("User");
            homeFrame.setVisible(true);
        });

        bottomPanel.add(homeBtn);

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }
}
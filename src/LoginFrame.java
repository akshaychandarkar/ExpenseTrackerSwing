import java.awt.*;
import javax.swing.*;

public class LoginFrame extends JFrame {

    public LoginFrame() {
        setTitle("Login Page");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(0, 1, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Login Page", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel userLabel = new JLabel("Username:");
        JTextField userField = new JTextField();

        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField();

        JButton loginBtn = new JButton("Login");
        loginBtn.setBackground(new Color(92, 184, 92));
        loginBtn.setForeground(Color.WHITE);

        JLabel errorLabel = new JLabel("", JLabel.CENTER);
        errorLabel.setForeground(Color.RED);

        JButton registerLink = new JButton("New user? Register here");
        registerLink.setBorderPainted(false);
        registerLink.setContentAreaFilled(false);
        registerLink.setForeground(Color.BLUE);

        loginBtn.addActionListener(e -> {
            String username = userField.getText();  // check data enter by user
            String password = new String(passField.getPassword());

            User user = DataStore.users.get(username);// Search user in DataStore
            if (user != null && user.getPassword().equals(password)) {
                this.dispose();
                HomeFrame homeFrame = new HomeFrame(username);
                homeFrame.setVisible(true);
            } else {
                errorLabel.setText("Invalid username or password");
            }
        });

        registerLink.addActionListener(e -> {
            this.dispose();             // Close Login window
            RegisterFrame registerFrame = new RegisterFrame();
            registerFrame.setVisible(true);
        });
        // Add components to panel
        panel.add(title);
        panel.add(userLabel);
        panel.add(userField);
        panel.add(passLabel);
        panel.add(passField);
        panel.add(loginBtn);
        panel.add(errorLabel);
        panel.add(registerLink);
        // Add components to jframe
        add(panel);
    }
}
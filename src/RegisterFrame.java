import java.awt.*;
import javax.swing.*;

public class RegisterFrame extends JFrame {

    public RegisterFrame() {
        setTitle("Registration");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);// Close application when window is closed
        setLocationRelativeTo(null);  // Open window at center of screen

        JPanel panel = new JPanel(); // to hold all componeents
        panel.setLayout(new GridLayout(0, 1, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Registration", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel userLabel = new JLabel("Username:");
        JTextField userField = new JTextField();

        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField();

        JLabel emailLabel = new JLabel("Email:");
        JTextField emailField = new JTextField();

        JLabel nameLabel = new JLabel("Full Name:");
        JTextField nameField = new JTextField();

        JButton registerBtn = new JButton("Register");
        registerBtn.setBackground(new Color(74, 118, 168));
        registerBtn.setForeground(Color.WHITE);

        JButton loginLink = new JButton("Already have an account? Login here");
        loginLink.setBorderPainted(false);
        loginLink.setContentAreaFilled(false);
        loginLink.setForeground(Color.BLUE);
         // Read values entered by user
        registerBtn.addActionListener(e -> {
            String username = userField.getText();
            String password = new String(passField.getPassword());
            String email = emailField.getText();
            String fullName = nameField.getText();
             // Create User object and store it in DataStore
            DataStore.users.put(username, new User(username, password, email, fullName));
            // Show success message
            JOptionPane.showMessageDialog(this, "Registration successful! Please login.");   

            this.dispose();
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
        });

        loginLink.addActionListener(e -> {
            this.dispose();
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
        });

        panel.add(title);
        panel.add(userLabel);
        panel.add(userField);
        panel.add(passLabel);
        panel.add(passField);
        panel.add(emailLabel);
        panel.add(emailField);
        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(registerBtn);
        panel.add(loginLink);

        add(panel);
    }
}
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login {
    private JFrame frame;
    private JTextField userText;
    private JPasswordField passwordText;

    public Login() {
        frame = new JFrame("Login Hospital Management System");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new java.awt.BorderLayout());  // Important: Set layout for the frame

        JPanel panel = new JPanel();
        panel.setLayout(null);
        frame.add(panel);

        // Label and Input for Username
        JLabel userLabel = new JLabel("User");
        userLabel.setBounds(10, 20, 80, 25);
        panel.add(userLabel);

        userText = new JTextField(20);
        userText.setBounds(100, 20, 165, 25);
        panel.add(userText);

        // Label and Input for Password
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setBounds(10, 50, 80, 25);
        panel.add(passwordLabel);

        passwordText = new JPasswordField();
        passwordText.setBounds(100, 50, 165, 25);
        panel.add(passwordText);

        // Button
        JButton button = new JButton("LOGIN");
        button.setBounds(100, 90, 100, 25);
        panel.add(button);


        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                checkLogin();
            }
        });
        frame.add(panel);
        frame.setVisible(true);
    }

    private void checkLogin() {
        System.out.println("Checking login...");
        String username = userText.getText();
        String password = new String(passwordText.getPassword());

        if (username.equals("admin") && password.equals("1234")) {
            JOptionPane.showMessageDialog(frame, "Login Successful!");
            frame.dispose(); // Close the login window
            new DashboardFrame(); // Open the dashboard
        } else {
            System.out.println("Login failed!");
            JOptionPane.showMessageDialog(frame, "Invalid username or password", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
}



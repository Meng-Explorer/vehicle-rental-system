import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class LoginForm extends JFrame {

    LoginForm() {
        JPanel panel = new JPanel(new GridLayout(2,2,1,1));
        JTextField txtUsername = new JTextField(15);
        JTextField txtPassword = new JTextField(15);
        JButton btnLogin = new JButton("Login");
        setTitle("Login Form");
        setLayout(new GridLayout(2,1,1,1));
        panel.add(new JLabel("Username:"));
        panel.add(txtUsername);
        panel.add(new JLabel("Password:"));
        panel.add(txtPassword);

        add(panel);
        add(btnLogin);

        setSize(400, 120);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}

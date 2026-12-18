import javax.swing.SwingUtilities;

public class App {

    public static void main(String[] a) {
        SwingUtilities.invokeLater(LoginForm::new);
    }
}

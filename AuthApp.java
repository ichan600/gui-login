import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class AuthApp extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;

    public AuthApp() {
        setTitle("User Authentication");
        setSize(500, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createSignupPanel(), "signup");
        mainPanel.add(createLoginPanel(), "login");
        mainPanel.add(createForgotPanel(), "forgot");

        add(mainPanel);
        cardLayout.show(mainPanel, "signup");

        setVisible(true);
    }

    private JTextField createTextField() {
        JTextField field = new JTextField();
        field.setPreferredSize(new Dimension(300, 35));
        field.setMaximumSize(new Dimension(300, 35));
        field.setMinimumSize(new Dimension(300, 35));
        return field;
    }

    private JPasswordField createPasswordField() {
        JPasswordField field = new JPasswordField();
        field.setPreferredSize(new Dimension(300, 35));
        field.setMaximumSize(new Dimension(300, 35));
        field.setMinimumSize(new Dimension(300, 35));
        return field;
    }

    private JPanel createCenteredForm(JComponent... components) {
        JPanel formPanel = new JPanel();
        formPanel.setBackground(Color.WHITE);
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));

        for (JComponent c : components) {
            c.setAlignmentX(Component.CENTER_ALIGNMENT);
            formPanel.add(Box.createRigidArea(new Dimension(0, 8)));
            formPanel.add(c);
        }
        return formPanel;
    }

    private JPanel createSignupPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        JLabel title = new JLabel("Create new Account", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 26));

        JLabel subtitle = new JLabel("Already Registered? Log in here.", SwingConstants.CENTER);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JTextField nameField = createTextField();
        JTextField emailField = createTextField();
        JPasswordField passwordField = createPasswordField();

        JTextField dobField = createTextField();
        dobField.setEditable(false);

        JButton dateButton = new JButton("📅 Select");
        dateButton.setFocusPainted(false);
        dateButton.setBackground(Color.LIGHT_GRAY);
        dateButton.setForeground(Color.BLACK);
        dateButton.setPreferredSize(new Dimension(100, 35));

        JPanel dobPanel = new JPanel();
        dobPanel.setBackground(Color.WHITE);
        dobPanel.setLayout(new BoxLayout(dobPanel, BoxLayout.X_AXIS));
        dobPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        dobPanel.add(dobField);
        dobPanel.add(Box.createRigidArea(new Dimension(5, 0)));
        dobPanel.add(dateButton);

        dateButton.addActionListener(e -> {
            JSpinner dateSpinner = new JSpinner(new SpinnerDateModel());
            JSpinner.DateEditor timeEditor = new JSpinner.DateEditor(dateSpinner, "dd/MM/yyyy");
            dateSpinner.setEditor(timeEditor);

            int option = JOptionPane.showConfirmDialog(
                    this,
                    dateSpinner,
                    "Select Date of Birth",
                    JOptionPane.OK_CANCEL_OPTION
            );
            if (option == JOptionPane.OK_OPTION) {
                Date selectedDate = (Date) dateSpinner.getValue();
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                dobField.setText(sdf.format(selectedDate));
            }
        });

        JButton signUpButton = new JButton("sign up");
        styleButton(signUpButton);

        JButton goLogin = createFlatLink("Go to Login");
        goLogin.addActionListener(e -> cardLayout.show(mainPanel, "login"));

        JPanel form = createCenteredForm(
                createLabel("NAME"), nameField,
                createLabel("EMAIL"), emailField,
                createLabel("PASSWORD"), passwordField,
                createLabel("DATE OF BIRTH"), dobPanel,
                signUpButton, goLogin
        );

        JPanel top = new JPanel(new GridLayout(2, 1));
        top.setBackground(Color.WHITE);
        top.add(title);
        top.add(subtitle);

        panel.add(top, BorderLayout.NORTH);
        panel.add(form, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        JLabel title = new JLabel("Login", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 26));

        JTextField emailField = createTextField();
        JPasswordField passwordField = createPasswordField();

        JButton loginButton = new JButton("log in");
        styleButton(loginButton);

        JButton forgotPassword = createFlatLink("forgot password");
        forgotPassword.addActionListener(e -> cardLayout.show(mainPanel, "forgot"));

        JButton backToSignup = createFlatLink("Create Account");
        backToSignup.addActionListener(e -> cardLayout.show(mainPanel, "signup"));

        JPanel form = createCenteredForm(
                createLabel("EMAIL"), emailField,
                createLabel("PASSWORD"), passwordField,
                loginButton, forgotPassword, backToSignup
        );

        panel.add(title, BorderLayout.NORTH);
        panel.add(form, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createForgotPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        JLabel title = new JLabel("Forgot Password", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 26));
        JLabel subtitle = new JLabel("New Password", SwingConstants.CENTER);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JTextField emailField = createTextField();

        JButton sendButton = new JButton("send");
        styleButton(sendButton);

        JButton goLogin = createFlatLink("Back to Login");
        goLogin.addActionListener(e -> cardLayout.show(mainPanel, "login"));

        JPanel form = createCenteredForm(
                createLabel("EMAIL"), emailField,
                sendButton, goLogin
        );

        JPanel top = new JPanel(new GridLayout(2, 1));
        top.setBackground(Color.WHITE);
        top.add(title);
        top.add(subtitle);

        panel.add(top, BorderLayout.NORTH);
        panel.add(form, BorderLayout.CENTER);
        return panel;
    }

    private void styleButton(JButton button) {
        button.setBackground(Color.BLACK);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("SansSerif", Font.BOLD, 15));
        button.setPreferredSize(new Dimension(300, 40));
        button.setMaximumSize(new Dimension(300, 40));
    }

    private JButton createFlatLink(String text) {
        JButton link = new JButton(text);
        link.setFocusPainted(false);
        link.setBorderPainted(false);
        link.setContentAreaFilled(false);
        link.setForeground(Color.GRAY);
        link.setFont(new Font("SansSerif", Font.PLAIN, 13));
        link.setAlignmentX(Component.CENTER_ALIGNMENT);
        return link;
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setFont(new Font("SansSerif", Font.PLAIN, 13));
        return label;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AuthApp::new);
    }
}

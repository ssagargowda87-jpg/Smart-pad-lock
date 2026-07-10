import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main extends JFrame implements ActionListener {

    // Correct PIN
    private final String correctPin = "1234";

    // Stores the entered PIN
    private String enteredPin = "";

    // GUI Components
    private JLabel statusLabel;
    private JPasswordField pinField;

    // Number buttons
    private JButton[] numberButtons = new JButton[10];

    // Other buttons
    private JButton clearButton;
    private JButton backButton;

    // Wrong attempt counter
    private int attempts = 0;

    public Main() {

        setTitle("Smart PadLock");
        setSize(400, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ===== TOP PANEL =====

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new GridLayout(3, 1));

        JLabel title = new JLabel("SMART PADLOCK", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        statusLabel = new JLabel("🔒 LOCKED", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 22));

        pinField = new JPasswordField();
        pinField.setHorizontalAlignment(JTextField.CENTER);
        pinField.setFont(new Font("Arial", Font.BOLD, 24));
        pinField.setEditable(false);

        topPanel.add(title);
        topPanel.add(statusLabel);
        topPanel.add(pinField);

        add(topPanel, BorderLayout.NORTH);

        // ===== BUTTON PANEL =====

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 3, 10, 10));

        String[] keys = {
                "1", "2", "3",
                "4", "5", "6",
                "7", "8", "9",
                "Clear", "0", "←"
        };

        for (String key : keys) {

            JButton button = new JButton(key);
            button.setFont(new Font("Arial", Font.BOLD, 20));
            button.addActionListener(this);
            buttonPanel.add(button);

            if (key.matches("\\d")) {
                numberButtons[Integer.parseInt(key)] = button;
            } else if (key.equals("Clear")) {
                clearButton = button;
            } else {
                backButton = button;
            }
        }

        add(buttonPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String key = e.getActionCommand();

        if (key.matches("\\d")) {

            if (enteredPin.length() < 4) {
                enteredPin += key;
                pinField.setText(enteredPin);
            }

            if (enteredPin.length() == 4) {
                checkPin();
            }

        } else if (key.equals("Clear")) {

            enteredPin = "";
            pinField.setText("");

        } else if (key.equals("←")) {

            if (enteredPin.length() > 0) {
                enteredPin = enteredPin.substring(0, enteredPin.length() - 1);
                pinField.setText(enteredPin);
            }
        }
    }

    private void checkPin() {

        if (enteredPin.equals(correctPin)) {

            statusLabel.setText("🔓 UNLOCKED");

            enteredPin = "";
            pinField.setText("");

            Timer timer = new Timer(5000, new ActionListener() {

                @Override
                public void actionPerformed(ActionEvent e) {
                    statusLabel.setText("🔒 LOCKED");
                }

            });

            timer.setRepeats(false);
            timer.start();

            attempts = 0;

        } else {

            attempts++;

            JOptionPane.showMessageDialog(
                    this,
                    "Wrong PIN!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);

            enteredPin = "";
            pinField.setText("");

            if (attempts >= 3) {

                disableButtons();

                statusLabel.setText("LOCKED FOR 30 SECONDS");

                Timer timer = new Timer(30000, new ActionListener() {

                    @Override
                    public void actionPerformed(ActionEvent e) {

                        enableButtons();
                        attempts = 0;
                        statusLabel.setText("🔒 LOCKED");

                    }

                });

                timer.setRepeats(false);
                timer.start();
            }
        }
    }

    private void disableButtons() {

        for (JButton b : numberButtons) {
            b.setEnabled(false);
        }

        clearButton.setEnabled(false);
        backButton.setEnabled(false);
    }

    private void enableButtons() {

        for (JButton b : numberButtons) {
            b.setEnabled(true);
        }

        clearButton.setEnabled(true);
        backButton.setEnabled(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new Main());

    }
}

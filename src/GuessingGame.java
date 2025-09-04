import javax.swing.*;
import java.awt.event.*;
import java.util.Random;

public class GuessingGame extends JFrame {

    private JTextField guessField;
    private JLabel messageLabel;
    private int secretNumber;

    public GuessingGame() {
        // config GUI
        setTitle("Number Guessing Game");
        setSize(350, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // generate random number
        secretNumber = new Random().nextInt(100) + 1;

        // generate GUI
        guessField = new JTextField(10);
        JButton guessButton = new JButton("Guess");
        messageLabel = new JLabel("Enter a number between 1 and 100:");

        JPanel panel = new JPanel();
        panel.add(messageLabel);
        panel.add(guessField);
        panel.add(guessButton);

        add(panel);

        // handle action button GUI
        guessButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int guess = Integer.parseInt(guessField.getText());

                    if (guess < 1 || guess > 100) {
                        messageLabel.setText("Out of range! Try a number between 1 and 100.");
                    } else if (guess < secretNumber) {
                        messageLabel.setText("Higher! Try again:");
                    } else if (guess > secretNumber) {
                        messageLabel.setText("Lower! Try again:");
                    } else {
                        messageLabel.setText("Congrats! You guessed it!");
                        guessButton.setEnabled(false);
                    }
                } catch (NumberFormatException ex) {
                    messageLabel.setText("Please enter a valid number.");
                }
                guessField.setText("");
                guessField.requestFocus();
            }
        });
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new GuessingGame().setVisible(true);
            }
        });
    }
}

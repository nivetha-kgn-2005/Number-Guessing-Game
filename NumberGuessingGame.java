import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class NumberGuessingGame extends Frame implements ActionListener {
    Label instructionLabel, resultLabel;
    TextField guessField;
    Button guessButton, restartButton;
    int randomNumber;

    public NumberGuessingGame() {
        // Frame settings
        setTitle("Number Guessing Game");
        setSize(400, 200);
        setLayout(new FlowLayout());
        setVisible(true);

        // Initialize components
        instructionLabel = new Label("Guess a number between 1 and 100:");
        guessField = new TextField(10);
        guessButton = new Button("Guess");
        restartButton = new Button("Restart");
        resultLabel = new Label("");

        // Add components to frame
        add(instructionLabel);
        add(guessField);
        add(guessButton);
        add(restartButton);
        add(resultLabel);

        // Add action listeners
        guessButton.addActionListener(this);
        restartButton.addActionListener(this);

        // Generate random number
        generateRandomNumber();

        // Close on window exit
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }

    public void generateRandomNumber() {
        Random rand = new Random();
        randomNumber = rand.nextInt(100) + 1;
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == guessButton) {
            String guessText = guessField.getText();
            try {
                int guess = Integer.parseInt(guessText);
                if (guess == randomNumber) {
                    resultLabel.setText("Correct! The number was " + randomNumber);
                } else if (guess < randomNumber) {
                    resultLabel.setText("Too Low! Try again.");
                } else {
                    resultLabel.setText("Too High! Try again.");
                }
            } catch (NumberFormatException e) {
                resultLabel.setText("Please enter a valid number.");
            }
        } else if (ae.getSource() == restartButton) {
            generateRandomNumber();
            resultLabel.setText("Game restarted! Guess again.");
            guessField.setText("");
        }
    }

    public static void main(String[] args) {
        new NumberGuessingGame();
    }
}

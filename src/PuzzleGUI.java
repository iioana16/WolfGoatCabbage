import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PuzzleGUI extends JFrame {
    private JPanel puzzleGui;
    private JTextArea leftBankTextArea;
    private JTextArea rightBankTextArea;
    private JButton cabbageButton;
    private JButton goatButton;
    private JButton farmerButton;
    private JButton wolfButton;
    private State currentState = new State(0, 0, 0, 0);

    public PuzzleGUI() {
        super("Puzzle");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(puzzleGui);
        setMinimumSize(new Dimension(500, 300));
        pack();
        setLocationRelativeTo(null);

        updateBankTextAreas();//initializare stare initiala

        farmerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                moveFarmer();
            }
        });

        wolfButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                moveWolf();
            }
        });

        goatButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                moveGoat();
            }
        });

        cabbageButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                moveCabbage();
            }
        });

        setVisible(true);
    }

    private void moveFarmer() {
        State newState = new State(1 - currentState.farmer, currentState.wolf, currentState.goat, currentState.cabbage);
        performMove(newState, "farmer");
    }

    private void moveWolf() {
        State newState = new State(1 - currentState.farmer, 1 - currentState.wolf, currentState.goat, currentState.cabbage);
        performMove(newState, "wolf");
    }

    private void moveGoat() {
        State newState = new State(1 - currentState.farmer, currentState.wolf, 1 - currentState.goat, currentState.cabbage);
        performMove(newState, "goat");
    }

    private void moveCabbage() {
        State newState = new State(1 - currentState.farmer, currentState.wolf, currentState.goat, 1 - currentState.cabbage);
        performMove(newState, "cabbage");
    }

    private void performMove(State newState, String movedObject) {
        if (isValidMove(newState)) {
            currentState = newState;
            updateBankTextAreas();

            if (currentState.isGoal()) {
                JOptionPane.showMessageDialog(this, "You found the solution!");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Invalid move!");
        }
    }

    private boolean isValidMove(State newState) {
        return newState.isValid();
    }

    private void updateBankTextAreas() {
        leftBankTextArea.setText(currentState.getLeftBankState());
        rightBankTextArea.setText(currentState.getRightBankState());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(PuzzleGUI::new);
    }
}

package break_through;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Window extends BaseWindow {
    private final int size;
    private Model model;
    private final JLabel label;
    private final MainWindow mainWindow;
    private JButton[][] buttons;
    private int selectedRow = -1;
    private int selectedCol = -1;

    public Window(int size, MainWindow mainWindow) {
        this.size = size;
        this.mainWindow = mainWindow;
        mainWindow.getWindowList().add(this);
        model = new Model(size);

        JPanel top = new JPanel();
        label = new JLabel();
        updateLabelText();

        JButton newGameButton = new JButton();
        newGameButton.setText("New Game");
        newGameButton.addActionListener(e -> newGame());

        top.add(label);
        top.add(newGameButton);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(size, size));
        buttons = new JButton[size][size];

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                addButton(mainPanel, i, j);
            }
        }

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(top, BorderLayout.NORTH);
        getContentPane().add(mainPanel, BorderLayout.CENTER);
    }

    private void addButton(JPanel panel, final int i, final int j) {
        final JButton button = new JButton();
        button.setText(Character.toString(model.getBoard()[i][j]));
        button.addActionListener(e -> handleButtonClick(i, j));
        buttons[i][j] = button;
        panel.add(button);
    }

    private void handleButtonClick(int i, int j) {
        if (selectedRow == -1 && selectedCol == -1) {
            // First click - select the piece to move
            if (model.getBoard()[i][j] == model.getCurrentPlayer().getSymbol()) {
                selectedRow = i;
                selectedCol = j;
                buttons[i][j].setBackground(Color.YELLOW); 
            } else {
                JOptionPane.showMessageDialog(this, "Invalid selection. Select your own piece.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            if (i >= 0 && j >= 0 && i < size && j < size) { 
                boolean moveMade = model.movePiece(selectedRow, selectedCol, i, j);
                if (moveMade) {
                    updateBoard();
                    if (model.checkWin(i)) {
                        JOptionPane.showMessageDialog(this, model.getCurrentPlayer().getName() + " wins!", "Game Over", JOptionPane.INFORMATION_MESSAGE);
                        newGame();
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid move. Try again.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
            if (selectedRow >= 0 && selectedRow < size && selectedCol >= 0 && selectedCol < size) {
                buttons[selectedRow][selectedCol].setBackground(null);
            }
            selectedRow = -1;
            selectedCol = -1;
        }
    }

    private void updateBoard() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                buttons[i][j].setText(Character.toString(model.getBoard()[i][j]));
                buttons[i][j].setBackground(null); 
            }
        }
        updateLabelText();
    }

    private void updateLabelText() {
        label.setText("Current Player: " + model.getCurrentPlayer().getName());
    }

    private void newGame() {
        model.resetGame();
        updateBoard();
        selectedRow = -1;
        selectedCol = -1;
    }
}

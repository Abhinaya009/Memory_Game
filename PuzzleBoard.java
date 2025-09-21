import java.awt.*;
import java.awt.event.*;

public class PuzzleBoard extends Frame implements ActionListener {
    private static final int SIZE = 8;
    private Button[] buttons;
    private PuzzleLogic logic;
    private int firstPick = -1, secondPick = -1;
    private boolean checking = false;

    public PuzzleBoard() {
        logic = new PuzzleLogic();
        setTitle("Number Match Puzzle");
        setSize(450, 450);
        setLayout(new GridLayout(2, 4));

        buttons = new Button[SIZE];
        for (int i = 0; i < SIZE; i++) {
            buttons[i] = new Button("?");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 26));
            buttons[i].setBackground(new Color(200, 220, 255));
            buttons[i].addActionListener(this);
            add(buttons[i]);
        }

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
            }
        });

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (checking) return;

        for (int i = 0; i < SIZE; i++) {
            if (e.getSource() == buttons[i] && !logic.getTiles()[i].isRevealed()) {
                buttons[i].setLabel(logic.getTiles()[i].getSymbol());
                buttons[i].setBackground(Color.ORANGE);

                if (firstPick == -1) {
                    firstPick = i;
                } else if (firstPick != i) {
                    secondPick = i;
                    verifyMatch();
                }
                break;
            }
        }
    }

    private void verifyMatch() {
        checking = true;

        if (logic.checkMatch(firstPick, secondPick)) {
            logic.markRevealed(firstPick, secondPick);
            buttons[firstPick].setBackground(Color.GREEN);
            buttons[secondPick].setBackground(Color.GREEN);
            buttons[firstPick].setEnabled(false);
            buttons[secondPick].setEnabled(false);

            new java.util.Timer().schedule(new java.util.TimerTask() {
                public void run() {
                    reset();
                    if (logic.allRevealed()) showWinPopup();
                }
            }, 600);
        } else {
            new java.util.Timer().schedule(new java.util.TimerTask() {
                public void run() {
                    buttons[firstPick].setLabel("?");
                    buttons[secondPick].setLabel("?");
                    buttons[firstPick].setBackground(new Color(200, 220, 255));
                    buttons[secondPick].setBackground(new Color(200, 220, 255));
                    reset();
                }
            }, 1000);
        }
    }

    private void reset() {
        firstPick = -1;
        secondPick = -1;
        checking = false;
    }

    private void showWinPopup() {
        Dialog win = new Dialog(this, "Victory!", true);
        win.setLayout(new FlowLayout());
        win.add(new Label("🎉 Great job! You matched all numbers!"));

        Button playAgain = new Button("Play Again");
        playAgain.addActionListener(e -> {
            win.dispose();
            dispose();
            new PuzzleBoard();
        });
        win.add(playAgain);

        Button exit = new Button("Exit");
        exit.addActionListener(e -> System.exit(0));
        win.add(exit);

        win.setSize(300, 150);
        win.setLocationRelativeTo(this);
        win.setVisible(true);
    }

    public static void main(String[] args) {
        new PuzzleBoard();
    }
}

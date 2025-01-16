package break_through;

import java.util.List;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.BoxLayout;
import javax.swing.JButton;

public class MainWindow extends BaseWindow {

    private List<Window> gameWindows = new ArrayList<>();

    public MainWindow() {
        JButton small = new JButton();
        small.setText("4X4");
        small.addActionListener(getActionListener(4));

        JButton medium = new JButton();
        medium.setText("6X6");
        medium.addActionListener(getActionListener(6));

        JButton big = new JButton();
        big.setText("8X8");
        big.addActionListener(getActionListener(8));

        getContentPane().setLayout(
                new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        getContentPane().add(small);
        getContentPane().add(medium);
        getContentPane().add(big);
    }

    private ActionListener getActionListener(final int size) {
        return new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Window window = new Window(size, MainWindow.this);
                window.setVisible(true);
                gameWindows.add(window);
            }
        };
    }

    public List<Window> getWindowList() {
        return gameWindows;
    }
}

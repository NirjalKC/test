package spaceinvaders;

import javax.swing.JFrame;
import javax.swing.*;
import spaceinvaders.menu.GameMenuBar;


public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Space Invaders with Images");
            SpaceInvadersUI game = new SpaceInvadersUI();

            GameMenuBar menuBar = new GameMenuBar(game);
            frame.setJMenuBar(menuBar);

            frame.add(game);
            frame.setSize(600, 700);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}

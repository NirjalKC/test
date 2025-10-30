package spaceinvaders.menu;

import javax.swing.*;

public class GameMenuBar extends JMenuBar {

    private spaceinvaders.SpaceInvadersUI gameUI;
    private spaceinvaders.ImageSelection imageSelection;

    public GameMenuBar(spaceinvaders.SpaceInvadersUI ui){
        this.gameUI = ui;
        this.imageSelection = ui.imageSelection;

        JMenu shooterImageMenu = new JMenu("Shooter Image");
        JMenu invaderImageMenu = new JMenu("Invader Image");
        JMenu bulletTypeMenu = new JMenu("Bullet Type");
        JMenu musicMenu = new JMenu("Music");

        this.add(shooterImageMenu);
        this.add(invaderImageMenu);
        this.add(bulletTypeMenu);
        this.add(musicMenu);

    }

    
}

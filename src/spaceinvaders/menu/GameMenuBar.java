package spaceinvaders.menu;

import javax.swing.*;

public class GameMenuBar extends JMenuBar {

    private spaceinvaders.SpaceInvadersUI gameUI;
    private spaceinvaders.ImageSelection imageSelection;

    public GameMenuBar(spaceinvaders.SpaceInvadersUI ui){
        this.gameUI = ui;
        this.imageSelection = ui.imageSelection;
        

    }

    
}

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

        //shooter image 1
        JMenuItem shooter1 = new JMenuItem("Default (Smiley)");
        shooter1.addActionListener(
            new ImageFromResourceAction(imageSelection, "/spaceinvaders/resources/ShooterImage.png")
        );

        //shooter image 2
        JMenuItem shooter2 = new JMenuItem("Default (Angry)"); 
        shooter2.addActionListener(
            new ImageFromResourceAction(imageSelection, "/spaceinvaders/resources/InvaderImage.png")
        );
        
        //shooter image 3
        JMenuItem shooter3 = new JMenuItem("Default (Dragon)");
        shooter3.addActionListener(
            new ImageFromResourceAction(imageSelection, "/spaceinvaders/resources/MyThirdImage.png")
        );
        
        //invader image 1
        JMenuItem invader1 = new JMenuItem("Default (Smiley)");
        invader1.addActionListener(
            new ImageFromResourceAction(imageSelection, "/spaceinvaders/resources/InvaderImage.png")
        );
        
        //invader image 2
        JMenuItem invader2 = new JMenuItem("Default (Angry)");
        invader2.addActionListener(
            new ImageFromResourceAction(imageSelection, "/spaceinvaders/resources/InvaderImage.png")
        );
        
        //invader image 3
        JMenuItem invader3 = new JMenuItem("Default (Dragon)");
        invader3.addActionListener( 
            new ImageFromResourceAction(imageSelection, "/spaceinvaders/resources/MyThirdImage.png")
        );

        this.add(shooterImageMenu);
        this.add(invaderImageMenu);
        this.add(bulletTypeMenu);
        this.add(musicMenu);


        shooterImageMenu.add(shooter1);
        shooterImageMenu.add(shooter2);
        shooterImageMenu.add(shooter3);
        shooterImageMenu.addSeparator();

        invaderImageMenu.add(invader1);
        invaderImageMenu.add(invader2);
        invaderImageMenu.add(invader3);
        invaderImageMenu.addSeparator();
    }

    
}

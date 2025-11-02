package spaceinvaders.menu;

import javax.swing.*;
import spaceinvaders.GameState;

public class GameMenuBar extends JMenuBar {

    private spaceinvaders.SpaceInvadersUI gameUI;
    private spaceinvaders.ImageSelection imageSelection;
    private GameState gameState;
    private MusicPlayer musicPlayer;

    public GameMenuBar(spaceinvaders.SpaceInvadersUI ui){
        this.gameUI = ui;
        this.imageSelection = ui.imageSelection;
        this.gameState = ui.getGameState();
        this.musicPlayer = ui.getMusicPlayer();

        JMenu shooterImageMenu = new JMenu("Shooter Image");
        JMenu invaderImageMenu = new JMenu("Invader Image");
        JMenu bulletTypeMenu = new JMenu("Bullet Type");
        JMenu musicMenu = new JMenu("Music");
        JMenu challengeMenu = new JMenu("Challenge Mode");

        //shooter image 1
        JMenuItem shooter1 = new JMenuItem("Default (Smiley)");
        shooter1.addActionListener(
            new ImageFromResourceAction(imageSelection, "/spaceinvaders/resources/ShooterImage.png", "Shooter")
        );

        //shooter image 2
        JMenuItem shooter2 = new JMenuItem("Default (Angry)"); 
        shooter2.addActionListener(
            new ImageFromResourceAction(imageSelection, "/spaceinvaders/resources/InvaderImage.png", "Shooter")
        );
        
        //shooter image 3
        JMenuItem shooter3 = new JMenuItem("Default (Dragon)");
        shooter3.addActionListener(
            new ImageFromResourceAction(imageSelection, "/spaceinvaders/resources/MyThirdImage.png", "Shooter")
        );
        //shooter from url
        JMenuItem shooter4 = new JMenuItem("Load from URL...");
        shooter4.addActionListener(
            new ImageFromUrl(imageSelection, "Shooter") // Pass "Shooter"
        );
        //invader image 1
        JMenuItem invader1 = new JMenuItem("Default (Smiley)");
        invader1.addActionListener(
            new ImageFromResourceAction(imageSelection, "/spaceinvaders/resources/InvaderImage.png", "Invader")
        );
        
        //invader image 2
        JMenuItem invader2 = new JMenuItem("Default (Angry)");
        invader2.addActionListener(
            new ImageFromResourceAction(imageSelection, "/spaceinvaders/resources/InvaderImage.png", "Invader")
        );
        
        //invader image 3
        JMenuItem invader3 = new JMenuItem("Default (Dragon)");
        invader3.addActionListener( 
            new ImageFromResourceAction(imageSelection, "/spaceinvaders/resources/MyThirdImage.png", "Invader")
        );
        //invader from url
        JMenuItem invader4 = new JMenuItem("Load from URL...");
        invader4.addActionListener(
            new ImageFromUrl(imageSelection, "Invader") // Pass "Invader"
        );
        //bullet type 1
        JMenuItem bulletType1 = new JMenuItem("Default (Bullet)");
        bulletType1.addActionListener(
            new ImageFromResourceAction(imageSelection, "/spaceinvaders/resources/BulletType.png", "Bullet")
        );

        //bullet type 2
        JMenuItem bulletType2 = new JMenuItem("Default (Bullet)");
        bulletType2.addActionListener(
            new ImageFromResourceAction(imageSelection, "/spaceinvaders/resources/BulletType.png", "Bullet")
        );

        //bullet type 3
        JMenuItem bulletType3 = new JMenuItem("Default (Bullet)");
        bulletType3.addActionListener(
            new ImageFromResourceAction(imageSelection, "/spaceinvaders/resources/BulletType.png", "Bullet")
        );
        //bullet from url
        JMenuItem bullet4 = new JMenuItem("Load from URL...");
        bullet4.addActionListener(
            new ImageFromUrl(imageSelection, "Bullet") // Pass "Bullet"
        );

        //music 1
        JMenuItem music1 = new JMenuItem("Default (Music)");
        music1.addActionListener(
            new MusicAction(musicPlayer, "/spaceinvaders/resources/music.wav")
        );
        //music 2
        JMenuItem music2 = new JMenuItem("Default (Music)");
        music2.addActionListener(
            new MusicAction(musicPlayer, "/spaceinvaders/resources/music2.wav")
        );

        //music 3
        JMenuItem music3 = new JMenuItem("Default (Music)");
        music3.addActionListener(
            new MusicAction(musicPlayer, "/spaceinvaders/resources/music3.wav")
        );

        //music from url
        JMenuItem musicFromUrl = new JMenuItem("Load from URL...");
        musicFromUrl.addActionListener(
            new MusicFromUrlAction(musicPlayer)
        );

        JMenuItem challengeOn = new JMenuItem("On");
        challengeOn.addActionListener(
            new ChallengeModeAction(gameState, gameUI, true)
        );

        
        JMenuItem challengeOff = new JMenuItem("Off");
        challengeOff.addActionListener(
            new ChallengeModeAction(gameState, gameUI, false)
        ); 

        this.add(shooterImageMenu);
        this.add(invaderImageMenu);
        this.add(bulletTypeMenu);
        this.add(musicMenu);
        this.add(challengeMenu);


        shooterImageMenu.add(shooter1);
        shooterImageMenu.add(shooter2);
        shooterImageMenu.add(shooter3);
        shooterImageMenu.addSeparator();
        shooterImageMenu.add(shooter4);
        

        invaderImageMenu.add(invader1);
        invaderImageMenu.add(invader2);
        invaderImageMenu.add(invader3);
        invaderImageMenu.addSeparator();
        invaderImageMenu.add(invader4);

        bulletTypeMenu.add(bulletType1);
        bulletTypeMenu.add(bulletType2);
        bulletTypeMenu.add(bulletType3);
        bulletTypeMenu.addSeparator();
        bulletTypeMenu.add(bullet4);

        musicMenu.add(music1);
        musicMenu.add(music2);
        musicMenu.add(music3);
        musicMenu.add(musicFromUrl);
        musicMenu.addSeparator();
        


        challengeMenu.add(challengeOn);
        challengeMenu.add(challengeOff);
        
        
    }

    
}

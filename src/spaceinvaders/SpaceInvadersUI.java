package spaceinvaders;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;
import spaceinvaders.menu.MusicPlayer;

public class SpaceInvadersUI extends JPanel implements ActionListener, KeyListener {

    private final Timer timer;
    public ArrayList<InvaderBox> invaderboxes;
    public ArrayList<Bullet> bullets;
    public Random random;
    public boolean isFiring;
    private long lastFireTime = 0;
    private final long fireCooldown = 200;
    public boolean moveLeft, moveRight;
    private final ListenerActions listenerActions;
    public final ImageSelection imageSelection;
    private final PaintingActions paintingActions;
    private int shooter_width = 50;
    private int shooter_height = 60;
    private int shooter_X_Coordinate = 200;
    public static int breakpointcounter = 0;
    private MusicPlayer musicPlayer;
    private GameState gameState;
    private JButton restartButton;

    // Constructor
    public SpaceInvadersUI() {
        //
        timer = new Timer(20, this); // 20ms delay for smoother animations
        invaderboxes = new ArrayList<>(); // Need to describe what ArrayList<> is.
        bullets = new ArrayList<>();
        random = new Random();
        moveLeft = false;
        moveRight = false;
        listenerActions = new ListenerActions();
        imageSelection = new ImageSelection();
        paintingActions = new PaintingActions();
        gameState = new GameState();
        musicPlayer = new MusicPlayer();
        new Thread(() -> {
            musicPlayer.playMusic("/spaceinvaders/resources/music.wav");
        }).start();

        
        this.setLayout(null); 
        restartButton = new JButton("Restart");
        restartButton.setBounds(250, 400, 100, 50); 
        restartButton.setVisible(false);
        restartButton.addActionListener(e -> restartGame()); 
        this.add(restartButton);
        

        setFocusable(true);
        addKeyListener(this);
        timer.start();
        // For debugging

        // Set images
        imageSelection.setGameImages();

        setFocusable(true);
        addKeyListener(this);
        timer.start();
    }
    public GameState getGameState() {
        return gameState;
    }


    public void restartGame() {
        gameState.resetGame();
        invaderboxes.clear();
        bullets.clear();
      
        setShooter_X_Coordinate(200);
        moveLeft = false;
        moveRight = false;
        isFiring = false;
        restartButton.setVisible(false);

        timer.start();

        this.requestFocusInWindow();
    }

    public void stopGame(){
        timer.stop();
        restartButton.setVisible(true);
        repaint();
    }


    public MusicPlayer getMusicPlayer() {
        return musicPlayer;
    }

    @Override
    // Perhaps change this to specifically look for timer event or move all code to
    // ListenerActions and add overloading
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == timer) {
        if (gameState.isGameOver()) {
            stopGame();
            return;
        }}
        listenerActions.updatePositions(this);
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        listenerActions.keyPressed(e, this);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        listenerActions.keyReleased(e, this);
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used. Not providing an implementation Violates Interface Segregation
        // Principle
        // Could be used for character keys.
    }

    @Override
    // Let's move these methods into a separate PaintUI class
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        setBackground(Color.BLACK);

        if (getGameState().isGameOver()) {
            paintingActions.drawGameOver(g, this);

        } else{

            // Draw shooter (rectangle)
            paintingActions.drawShooter(g, this);

            // Draw falling invaderboxes (as images)
            paintingActions.drawInvaders(g, invaderboxes, imageSelection.getInvaderImage(), this);

            // Draw bullets (bullets)
            paintingActions.drawBullets(g, bullets,this);

            // Draw collision flash
            paintingActions.drawCollisionFlash(g, this);

        }
        
        // Draw score
        paintingActions.drawScore(g, this);

        // Draw health 
        paintingActions.drawHealth(g, this);
        
        
            
    }


    public int getShooterWidth() {
        return (shooter_width);
    }

    public int getShooterHeight() {
        return (shooter_height);
    }

    public int getShooter_X_Coordinate() {
        return (shooter_X_Coordinate);
    }

    public void setShooter_X_Coordinate(int shooter_X) {
        shooter_X_Coordinate = shooter_X;
    }

    public long getLastFireTime() {
        return lastFireTime;
    }

    public long getFireCooldown() {
        return fireCooldown;
    }
    public void setLastFireTime(long currentTime) { 
        lastFireTime = currentTime;
    }

    // These are the characters or objects used in the game. Create a shooter class
    // thing.

    // Inner class representing falling invaderboxes
    public class InvaderBox {
        int x, y, size;

        public InvaderBox(int x, int y, int size) {
            this.x = x;
            this.y = y;
            this.size = size;
        }
    }

    // Inner class representing bullets (bullets)
    // Look for Java bullet class
    public class Bullet {
        int x, y;

        public Bullet(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
}

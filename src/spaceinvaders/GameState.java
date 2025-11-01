package spaceinvaders;

import java.awt.Rectangle;

public class GameState {
    private int score;
    private int health;
    private boolean isChallengeMode;
    private boolean isGameOver; 

    
    private final int STARTING_HEALTH = 3;

    private Rectangle collisionFlashRect;
    private long collisionFlashStartTime;
    private static final long FLASH_DURATION = 150; // 200ms

    public GameState() {
        resetGame();
    }

    public void resetGame() {
        this.score = 0;
        this.health = STARTING_HEALTH;
        this.isGameOver = false;
        this.collisionFlashRect = null;
        this.collisionFlashStartTime = 0;

    }

    // Score Methods
    public void increaseScore() {
        this.score++;
    }

    public int getScore() {
        return score;
    }

    // Health Methods
    public void decreaseHealth() {
        if (isChallengeMode) {
            this.health--;
            if (this.health <= 0) {
                this.health = 0;
                this.isGameOver = true;
            }
        }
    }

    public int getHealth() {
        return health;
    }


    // Challenge Mode Methods
    public void setChallengeMode(boolean isActive) {
        this.isChallengeMode = isActive;
    }

    public boolean isChallengeMode() {
        return isChallengeMode;
    }

    public boolean isGameOver() {
        return isGameOver;
    }

    public void triggerCollisionFlash(Rectangle collisionArea) {
        this.collisionFlashRect = collisionArea;
        this.collisionFlashStartTime = System.currentTimeMillis();
    }

    public Rectangle getActiveCollisionFlash() {
        if (this.collisionFlashRect != null && 
            (System.currentTimeMillis() - collisionFlashStartTime < FLASH_DURATION)) {
            return this.collisionFlashRect;
        } else {
            // Flash is over, so clear it
            this.collisionFlashRect = null;
            return null;
        }
    }


    
}

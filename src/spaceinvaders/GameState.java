package spaceinvaders;

public class GameState {
    private int score;
    private int health;
    private boolean isChallengeMode;
    private boolean isGameOver; 
    
    private final int STARTING_HEALTH = 3;

    public GameState() {
        resetGame();
    }

    public void resetGame() {
        this.score = 0;
        this.health = STARTING_HEALTH;
        this.isGameOver = false;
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


    
}

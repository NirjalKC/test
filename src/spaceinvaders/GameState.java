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


    
}

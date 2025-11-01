package spaceinvaders.menu;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spaceinvaders.GameState;
import spaceinvaders.SpaceInvadersUI;


//All this class does is to toggle the challenge mode on and off 
public class ChallengeModeAction implements ActionListener {

    private GameState gameState;
    private SpaceInvadersUI gameUI;
    private boolean challengeModeOn;

    public ChallengeModeAction(GameState gameState, SpaceInvadersUI gameUI, boolean challengeModeOn) {
        this.gameState = gameState;
        this.gameUI = gameUI;
        this.challengeModeOn = challengeModeOn;
        System.out.println("Challenge mode set to: " + challengeModeOn);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        gameState.setChallengeMode(challengeModeOn);
        gameUI.restartGame();
    }


    
}

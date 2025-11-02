package spaceinvaders;

import java.awt.Graphics;
import java.awt.Color;

public class PaintUI {
    private PaintingActions paintingActions;

    public PaintUI() { 
        this.paintingActions = new PaintingActions();       
}
public void render(Graphics g, SpaceInvadersUI game) {
    g.setColor(Color.BLACK);
    g.fillRect(0, 0, game.getWidth(), game.getHeight());
    if (game.getGameState().isGameOver()) {
        paintingActions.drawGameOver(g, game);
    } else {
        paintingActions.drawShooter(g, game);
        paintingActions.drawInvaders(g, game.invaderboxes, game.imageSelection.getInvaderImage(), game);
        paintingActions.drawBullets(g, game.bullets, game);
        paintingActions.drawCollisionFlash(g, game);
    }
    paintingActions.drawScore(g, game);
    paintingActions.drawHealth(g, game);
}
}
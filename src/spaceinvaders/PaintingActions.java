package spaceinvaders;

import java.awt.*;

public class PaintingActions {

    public PaintingActions() {

    }

    public void drawShooter(Graphics g, SpaceInvadersUI game) {
        Image shooter_image = game.imageSelection.getShooterImage();
        int shooter_height = game.getShooterHeight();
        int shooter_width = game.getShooterWidth();
        int shooter_X_Coordinate = game.getShooter_X_Coordinate();
        int shooter_Y_Coordinate = game.getHeight() - shooter_height;

        g.drawImage(shooter_image, shooter_X_Coordinate, shooter_Y_Coordinate, shooter_width, shooter_height, game);

    }

    public void drawScore(Graphics g, SpaceInvadersUI game) {
        int score = game.getGameState().getScore();
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, game.getHeight() - 20);
    }

    public void drawHealth(Graphics g, SpaceInvadersUI game) {
        // Only draw health if in challenge mode
        if (game.getGameState().isChallengeMode()) {
            int health = game.getGameState().getHealth();
            
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            
            String healthText = "Health: " + health;
            int stringWidth = g.getFontMetrics().stringWidth(healthText);
            g.drawString(healthText, game.getWidth() - stringWidth - 20, game.getHeight() - 20);
        }
    }

    public void drawCollisionFlash(Graphics g, SpaceInvadersUI game) {
        Rectangle flashRect = game.getGameState().getActiveCollisionFlash();
        if (flashRect != null) {
            g.setColor(new Color(255, 0, 0, 150));
            g.fillRect(flashRect.x, flashRect.y, flashRect.width, flashRect.height);
        }
    }

    public void drawInvaders(Graphics g, java.util.List<SpaceInvadersUI.InvaderBox> invaderboxes, Image invaderboxImage,
            SpaceInvadersUI game) {
        for (SpaceInvadersUI.InvaderBox invaderbox : invaderboxes) {
            g.drawImage(invaderboxImage, invaderbox.x, invaderbox.y, invaderbox.size, invaderbox.size, game);
        }
    }
    public void drawGameOver(Graphics g, SpaceInvadersUI game) {
        String msg = "Game Over";
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        
        
        FontMetrics fm = g.getFontMetrics();
        int msgWidth = fm.stringWidth(msg);
        int x = (game.getWidth() - msgWidth) / 2;
        int y = (game.getHeight() / 2) - 50; 
        
        g.drawString(msg, x, y);

        String scoreMsg = "Final Score: " + game.getGameState().getScore();
        g.setFont(new Font("Arial", Font.BOLD, 25));
        FontMetrics fmScore = g.getFontMetrics();
        int scoreWidth = fmScore.stringWidth(scoreMsg);
        int scoreX = (game.getWidth() - scoreWidth) / 2;
        
        g.drawString(scoreMsg, scoreX, y + 50);


    }

    public void drawBullets(Graphics g, java.util.List<SpaceInvadersUI.Bullet> bullets, SpaceInvadersUI game) {
        Image bulletImage = game.imageSelection.getBulletImage();

        if (bulletImage != null) {
            // If an image is loaded, draw the image for each bullet
            for (SpaceInvadersUI.Bullet bullet : bullets) {
                // You can adjust the size (10, 20) as needed
                g.drawImage(bulletImage, bullet.x - 5, bullet.y, 10, 20, game);
            }
        } else {
        g.setColor(Color.YELLOW);
        for (SpaceInvadersUI.Bullet bullet : bullets) {
            // Make the bullet into a triangle. Remember where the origin is on the game
            int[] xPoints = { bullet.x, bullet.x - 5, bullet.x + 5 };
            int[] yPoints = { bullet.y, bullet.y + 10, bullet.y + 10 };
            g.fillPolygon(xPoints, yPoints, 3);
        }
    }
}
}

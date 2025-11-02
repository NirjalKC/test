package spaceinvaders;

import java.awt.Rectangle;

public class Shooter {
    private int x;
    private int y;
    private int width;
    private int height;

    public Shooter(int startX, int startY, int width, int height) {
        this.x = startX;
        this.y = startY;
        this.width = width;
        this.height = height;
    }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public void moveLeft(int speed) {
        this.x -= speed;
    }

    public void moveRight(int speed) {
        this.x += speed;
    }
    public void setX(int x) {
        this.x = x;
    }
    public void setY(int y) {
        this.y = y;
    }
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
}

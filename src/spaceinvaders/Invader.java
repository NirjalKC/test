package spaceinvaders;

import java.awt.Rectangle;
public class Invader{
        public int x;
        public int y;
        public int size;
    
        public Invader(int x, int y, int size) {
            this.x = x;
            this.y = y;
            this.size = size;
        }
        public Rectangle getBounds() {
            return new Rectangle(x, y, size, size);
        }
    
}

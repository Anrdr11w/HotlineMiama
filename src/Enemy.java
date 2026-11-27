import java.util.Random;
import javax.swing.*;
import java.awt.*;
public class Enemy {
    private Random random = new Random();

    int enemyX = random.nextInt(4);
    int enemyY = random.nextInt(4);
    int size = 40;
    private double x;
    private double y;
    private double dx, dy;
    private double targetDX, targetDY;
    Enemy(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public void changeDirection() {
        dx = (random.nextInt(7) - 3) * 0.25;
        dy = (random.nextInt(7) - 3) * 0.25;
    }

    public void Move() {
        x += dx;
        y += dy;


    }
    public void proverka(int width, int height){
        if (x < 0) {
            x = 0;
        }

        if (x + size > width) {
            x = width - size;
        }

        if (y < 0) {
            y = 0;
        }
        if (y + size > height) {
            y = height - size;
        }
    }

    void draw(Graphics2D g) {
        g.setColor(new Color(255, 0, 0));
        g.fillRect((int)x,(int)y, size, size);
    }
}

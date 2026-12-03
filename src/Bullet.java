import javax.swing.*;
import java.awt.*;
public class Bullet{
    double x, y;
    double dx, dy;
    int speed = 10;
    int size = 6;

    public Bullet(double x, double y, double mouseX, double mouseY) {
        this.y = y;
        this.x = x;
        double a = Math.atan2(mouseY - y, mouseX - x);
        dx = speed * Math.cos(a);
        dy = speed * Math.sin(a);

    }
    public void Move() {
    x += dx;
    y += dy;



    }
    public void draw(Graphics2D g2) {
    g2.setColor(Color.YELLOW);
    g2.fillOval((int)x, (int)y, size, size);
}
}

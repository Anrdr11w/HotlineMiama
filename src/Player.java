import java.awt.Color;
import java.awt.Graphics2D;
class Player {
    private int playerX = 350;
    private int playerY = 250;
    private int speed = 5;
    int size = 24;

    Player(int playerX, int playerY) {
        this.playerX = playerX;
        this.playerY = playerY;
    }
    public void Up(){
        playerY = playerY - speed;

    }
    public void Down(){
        playerY = playerY + speed;

    }
    public void Left(){
        playerX = playerX - speed;

    }
    public void Right(){
        playerX = playerX + speed;

    }
    public void checkBounds(int width, int height) {
        if (playerX < 0) {
            playerX = 0;
        }

        if (playerX + size > width) {
            playerX = width - size;
        }

        if (playerY < 0) {
            playerY = 0;
        }

        if (playerY + size > height) {
            playerY = height - size;
        }
    }

    void draw(Graphics2D g) {
        g.setColor(new Color(60, 20, 160));
        g.fillRect(playerX, playerY, size, size);
    }

}
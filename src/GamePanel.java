import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class GamePanel extends JPanel implements KeyListener, MouseListener {
    private boolean up = false;
    private boolean down = false;
    private boolean left = false;
    private boolean right = false;
    private boolean mous = false;
    Timer timer = new Timer(16, e -> {
        update();
        repaint();
    });
    Timer timer_enemy = new Timer(1000, e -> {
        update_en();
        repaint();
    });


    Player player = new Player(100, 100);
    Enemy enemy = new Enemy(500, 200);
    ArrayList<Bullet> bullets = new ArrayList<>();

    public GamePanel() {
        this.setBackground(Color.DARK_GRAY);
        timer.start();
        timer_enemy.start();
        setFocusable(true);
        addKeyListener(this);
        addMouseListener(this);


    }


    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_W) {
            up = true;
            System.out.println("W");
        }
        if (e.getKeyCode() == KeyEvent.VK_S) {
            down = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_A) {
            left = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_D) {
            right = true;
        }


    }
    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_W) {
            up = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_S) {
            down = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_A) {
            left = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_D) {
            right = false;
        }
    }


    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        double mouseX = e.getX();
        double mouseY = e.getY();

        bullets.add(new Bullet(player.playerX + player.size / 2.0, player.playerY + player.size/ 2.0, mouseX, mouseY));

        mous = true;

    }







    @Override
    public void mouseReleased(MouseEvent e) {}
    @Override
    public void mouseClicked(MouseEvent e) {}

    @Override
    public void mouseEntered(MouseEvent e) {}

    @Override
    public void mouseExited(MouseEvent e) {}

    public void update_en(){
        enemy.changeDirection();
    }

    public void update(){

        if(up){
            player.Up();
            System.out.println("двигаюсь");
        }
        if(down){
            player.Down();

        }
        if(left){
            player.Left();

        }
        if(right){
            player.Right();


        }
        player.checkBounds(getWidth(), getHeight());
        enemy.proverka(getWidth(), getHeight());
        enemy.Move();

        for (Bullet bullet : bullets) {
            bullet.Move();
        }

    }



    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        player.draw(g2);
        enemy.draw(g2);

        for (Bullet bullet : bullets) {
            bullet.draw(g2);
        }
    }



}

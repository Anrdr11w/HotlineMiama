import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("GTA7");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);

        GamePanel panel = new GamePanel();

        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        panel.requestFocusInWindow();
    }
}
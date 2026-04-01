package pong;
import javax.swing.ImageIcon;
import javax.swing.JFrame;

public class Game {

    ImageIcon icon = new ImageIcon(getClass().getClassLoader().getResource("Pong.png"));

    public static void main(String[] args) {
        new Game();
    }

    public Game()   {
        JFrame window = new JFrame("Pong");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setLocationRelativeTo(null);

        window.setIconImage(icon.getImage());

        GamePanel gamePanel = new GamePanel();
        window.add(gamePanel);

        window.pack();

        window.setLocationRelativeTo(null);
        window.setVisible(true);

        gamePanel.StartGameThread();
    }
}
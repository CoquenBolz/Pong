package pong;
import javax.swing.JPanel;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.Random;
import java.awt.Dimension;
import java.awt.Font;

public class GamePanel extends JPanel implements Runnable{
    // Screen Settings
    final public int screenWidth = 768; // 768 pixels
    final public int screenHeight = 576; // 576 pixels

    KeyHandler keyH = new KeyHandler();
    Thread gameThread;
    Paddle p1 = new Paddle(10, this);
    Paddle p2 = new Paddle(742, this);
    Ball b = new Ball(this);

    // Random Speeds and Direction
    final public int[] speeds = {4, 5, 6};
    Random r = new Random();

    // GameOver
    final public int leftBorder = 10;
    final public int rightBorder = screenWidth - b.size - 10;
    private boolean gameOver = false;

    // Score
    int p1Score = 0;
    int p2Score = 0;
    boolean winner;

    // FPS
    int FPS = 60;

    public GamePanel()  {
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);

        this.addKeyListener(keyH);
        this.setFocusable(true);
    }

    private void initGame() {
        p1.y = p1.yInit;
        p2.y = p2.yInit;
        b.x = b.xInit;
        b.y = b.yInit;
        if(winner)  {
            b.xSpeed = -5;
            p1Score++;
        }
        else    {
            b.xSpeed = 5;
            p2Score++;
        }

        gameOver = false;
    }

    public void StartGameThread()   {
        gameThread = new Thread(this);
        gameThread.start();
    }

    public void run()   {
        double drawInterval = 1000000000/FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;

        while (gameThread != null)    {
            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;

            if(delta >= 1)  {
                //  UPDATE INFORMATION
                update();
                // DRAW THE SCREEN
                repaint();

                delta--;
            }
            
        }
    }
    
    public void update()    {

        if(b.x <= p1.x + p1.width && b.y + b.size >= p1.y && b.y <= p1.y + p1.height)    {
            b.xSpeed = speeds[r.nextInt(3)];
            b.x = p1.x + p1.width;
        }
        else if(b.x + b.size >= p2.x && b.y + b.size >= p2.y && b.y <= p2.y + p2.height) {
            b.xSpeed = -1 * speeds[r.nextInt(3)];
            b.x = p2.x - b.size;
        }

        if(b.x >= rightBorder)  {
            gameOver = true;
            winner = true;
        }
        else if(b.x <= leftBorder)   {
            gameOver = true;
            winner = false;
        }

        if(!gameOver)   {
            p1.update(keyH.wPressed, keyH.sPressed);
            p2.update(keyH.upPressed, keyH.downPressed);
            b.update();
        }
        else if(keyH.spacePressed)  {
            initGame();
        }
    }

    public void paintComponent(Graphics g)    {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D)g;
        p1.draw(g2);
        p2.draw(g2);
        b.draw(g2);

        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setFont(new Font("Algerian", Font.PLAIN, 40));
        g2.setColor(Color.WHITE);

        g2.drawString(p1Score + "|" + p2Score, screenWidth / 2 - 50, 50);

        if(gameOver)
            g2.drawString("Press Space to Play Again", screenWidth / 2 - 285, screenHeight / 2);

        g2.dispose();
    }
}

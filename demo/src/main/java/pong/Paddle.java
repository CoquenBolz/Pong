package pong;

import java.awt.Color;
import java.awt.Graphics2D;

public class Paddle {

    public int x, y;
    public int height = 96;
    public int width = 16;
    private int speed = 5;
    GamePanel gp;
    public int yInit;

    public Paddle(int x, GamePanel gp)    {
        this.x = x;
        this.gp = gp;
        yInit = gp.screenHeight / 2 - height / 2;
        y = yInit;
    }

    public void update(boolean up, boolean down)    {

        if(up && y >= 10)  {
            y -= speed;
        }
        else if(down && y <= gp.screenHeight - height - 10)   {
            y += speed;
        }
    }

    public void draw(Graphics2D g2)  {
        g2.setColor(Color.WHITE);
        g2.fillRect(x, y, width, height);
    }
    
}

package pong;

import java.awt.Color;
import java.awt.Graphics2D;

public class Ball {

    public int x;
    public int y;
    public int size = 16;
    public int xSpeed = 5;
    public int ySpeed = 5;
    private GamePanel gp;
    public int xInit;
    public int yInit;

    public Ball(GamePanel gp)   {
        this.gp = gp;
        xInit = gp.screenWidth/2 - size / 2;
        yInit = gp.screenHeight/2 - size / 2;
        x = xInit;
        y = yInit;
    }

    public void update()    {
        // this update only exists to update the x and y and bounce off the top and bottom walls i guess idek
        if(y <= 10 || y >= gp.screenHeight - size - 10)
            ySpeed *= -1;

        x += xSpeed;
        y += ySpeed;
    }

    public void draw(Graphics2D g2)  {
        g2.setColor(Color.WHITE);
        g2.fillRect(x, y, size, size);
    }
}

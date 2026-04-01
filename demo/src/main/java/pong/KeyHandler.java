package pong;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;
public class KeyHandler implements KeyListener{

    public boolean upPressed, downPressed, wPressed, sPressed, spacePressed;

    public void keyTyped(KeyEvent e)  {
    }

    public void keyPressed(KeyEvent e)    {
        int code = e.getKeyCode();

        if(code == KeyEvent.VK_W)
        wPressed = true;

        if(code == KeyEvent.VK_S)
        sPressed = true;

        if(code == KeyEvent.VK_UP)
        upPressed = true;

        if(code == KeyEvent.VK_DOWN)
        downPressed = true;

        if(code == KeyEvent.VK_SPACE)
        spacePressed = true;
    }

    public void keyReleased(KeyEvent e)   {
        int code = e.getKeyCode();

        if(code == KeyEvent.VK_W)
        wPressed = false;

        if(code == KeyEvent.VK_S)
        sPressed = false;

        if(code == KeyEvent.VK_UP)
        upPressed = false;

        if(code == KeyEvent.VK_DOWN)
        downPressed = false;

        if(code == KeyEvent.VK_SPACE)
        spacePressed = false;
    }
}

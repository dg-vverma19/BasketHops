package FlappyBird;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {

    public boolean jump;
   
    @Override
    public void keyTyped(KeyEvent e) {
        // not required for this game 
    }

    @Override
    public void keyPressed(KeyEvent e) {

        int code = e.getKeyCode();

        // only need space bar for flappy bird
        if (code == KeyEvent.VK_SPACE) {
            jump = true; 
        }

    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_SPACE) {
            jump = false; 
        }
    }


}

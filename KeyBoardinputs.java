
import java.awt.event.*;

public class KeyBoardinputs implements KeyListener {

    private gamepanel Gamepanel;

    public KeyBoardinputs(gamepanel Gamepanel) {
        System.out.println("keyboard inputs created");
        this.Gamepanel = Gamepanel;
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void keyPressed(KeyEvent e) {
        System.out.println("KEY PRESSED: " + e.getKeyCode());
        switch (e.getKeyCode()) {

            case KeyEvent.VK_W:

                Gamepanel.getGame().getPlayer().setUp(true);
                break;
            case KeyEvent.VK_A:

                Gamepanel.getGame().getPlayer().setLeft(true);
                break;
            case KeyEvent.VK_D:

                Gamepanel.getGame().getPlayer().setRight(true);
                break;
            case KeyEvent.VK_S:

                Gamepanel.getGame().getPlayer().setDown(true);
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_W:

                Gamepanel.getGame().getPlayer().setUp(false);
                break;
            case KeyEvent.VK_A:

                Gamepanel.getGame().getPlayer().setLeft(false);
                break;
            case KeyEvent.VK_D:

                Gamepanel.getGame().getPlayer().setRight(false);
                break;
            case KeyEvent.VK_S:

                Gamepanel.getGame().getPlayer().setDown(false);
                break;
        }

    }

}

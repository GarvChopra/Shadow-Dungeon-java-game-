
import java.awt.event.*;

public class Mouseinputs implements MouseListener, MouseMotionListener {

    private gamepanel Gamepanel;

    public Mouseinputs(gamepanel Gamepanel) {
        this.Gamepanel = Gamepanel;
   
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    
        if (e.getButton() == MouseEvent.BUTTON1) {
            Gamepanel.getGame().getPlayer().setAttacking(true);
        }
        // TODO Auto-generated method stub

    }

    @Override
    public void mousePressed(MouseEvent e) {
      
        if (e.getButton() == MouseEvent.BUTTON1) {
            Gamepanel.getGame().getPlayer().setAttacking(true);
        }
        if(e.getButton() == MouseEvent.BUTTON2) {
            Gamepanel.getGame().getPlayer().setAttacking(true);
        }
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseReleased(MouseEvent e) {
   
        if (e.getButton() == MouseEvent.BUTTON1) {
            Gamepanel.getGame().getPlayer().setAttacking(false);
        }
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseDragged(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseMoved(MouseEvent e) {
        //Gamepanel.chanegDelta(e.getX() , e.getY() );

    }

}

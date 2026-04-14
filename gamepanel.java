
import java.awt.*;
import javax.swing.*;


public class gamepanel extends JPanel {

    private game game;


    public gamepanel(game game) {
        this.game = game;
        Mouseinputs mouseinputs = new Mouseinputs(this);
     
        setPanelSize();
        addKeyListener(new KeyBoardinputs(this));
        addMouseListener(mouseinputs);
        addMouseMotionListener(mouseinputs);
        setFocusable(true);
    }

    @Override
    public void addNotify() {
        super.addNotify();
        requestFocus();
    }



    public void setPanelSize() {
        Dimension size = new Dimension(game.GAME_WIDTH, game.GAME_HEIGHT);
        
        setMinimumSize(size);
        setPreferredSize(size);
        setMaximumSize(size);
    }

   

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        game.render(g);
      

    }
    public game getGame() {
        return game;
    }

}

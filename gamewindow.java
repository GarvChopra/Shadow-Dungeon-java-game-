import java.awt.event.*;
import javax.swing.*;


public class gamewindow extends JFrame {

    public gamewindow(gamepanel Gamepanel) {
        System.out.println("game window created");

        
        add(Gamepanel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        pack();

        setVisible(true);
        addWindowFocusListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowLostFocus(WindowEvent e) {
                Gamepanel.getGame().WindowFocusLost();
            }
            @Override
            public void windowGainedFocus(WindowEvent e) {
                Gamepanel.requestFocusInWindow();
            }
        });
    }
}

import java.awt.Graphics;

public class game implements Runnable {

    private gamewindow Gamewindow;
    private gamepanel Gamepanel;
    private Thread gameThread;
    private final int FPS_SET = 120;
    private Player player;
    private LevelManager levelManager;

    public final static int TILES_DEFAULT_SIZE = 32;
    public final static int TILES_IN_WIDTH = 40;
    public final static int TILES_IN_HEIGHT = 25;
    public final static float SCALE = 1.5f;
    public final static int TILES_SIZE = (int) (TILES_DEFAULT_SIZE * SCALE);
    public final static int GAME_WIDTH = TILES_IN_WIDTH * TILES_SIZE;
    public final static int GAME_HEIGHT = TILES_IN_HEIGHT * TILES_SIZE;

    public game() {
        initClasses();
        Gamepanel = new gamepanel(this);
        Gamewindow = new gamewindow(Gamepanel);
        Gamepanel.requestFocusInWindow();

        startGameLoop();

    }

    private void initClasses() {
        levelManager = new LevelManager(this);
        player = new Player(200, 200,120,110);
        player.loadLvlData(levelManager.getCurrentLevel().getLvlData());

    }

    public void startGameLoop() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    public void update() {
        player.update();
        levelManager.update();
    }

    public void render(Graphics g) {
        levelManager.draw(g);
        player.render(g);

    }

    public void run() {

        double timePerFrame = 1000000000.0 / FPS_SET;
        long lastFrame = System.nanoTime();
        long now = System.nanoTime();

        int frames = 0;
        long lastCheck = System.currentTimeMillis();

        while (true) {
            now = System.nanoTime();
            if (now - lastFrame >= timePerFrame) {
                update();
                Gamepanel.repaint();
                lastFrame = now;
                frames++;
            }

            if (System.currentTimeMillis() - lastCheck >= 1000) {
                frames = 0;
                lastCheck = System.currentTimeMillis();

            }

        }

    }

    public void WindowFocusLost() {
        player.resetDirBooleans();
    }

    public Player getPlayer() {
        return player;
    }
}

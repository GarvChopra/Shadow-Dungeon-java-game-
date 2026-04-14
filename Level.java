
public class Level {

    private int[][] lvlData;

    public Level(int[][] lvlData) {
        this.lvlData = lvlData;
    }

    public int getSpriteIndex(int x, int y) {
        return lvlData[y][x];
    }

    public int getWidth() {
        return lvlData[0].length;
    }

    public int getHeight() {
        return lvlData.length;
    }

    public int[][] getLvlData() {
        return lvlData;
    }
}
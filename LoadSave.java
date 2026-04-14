
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;

public class LoadSave {

    public static final String PLAYER_ATLAS = "/player_sprites.png";
    public static final String LEVEL_ATLAS = "/outside_sprites.png";
    public static final String LEVEL_ONE_DATA = "/level_one_data.png";

    public static BufferedImage GetSpriteAtlas(String fileName) {

        BufferedImage img = null;
        InputStream is = LoadSave.class.getResourceAsStream(fileName);
        try {
            img = ImageIO.read(is);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return img;
    }

    public static int[][] GetLevelData() {
  
        BufferedImage img = GetSpriteAtlas(LEVEL_ONE_DATA);
        int[][] lvlData = new int[img.getHeight()][img.getWidth()];
        for (int j = 0; j < img.getHeight(); j++) {
            for (int i = 0; i < img.getWidth(); i++) {
                if (i >= img.getWidth() || j >= img.getHeight()) {
                    continue; // safety check
                }
                Color color = new Color(img.getRGB(i, j));

                int val = color.getRed() ;
                if (val >= 48) {
                    val = 0;
                }
                lvlData[j][i] = val;

            }
        }
        return lvlData;
    }

}

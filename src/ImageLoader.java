import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.io.IOException;
import javax.imageio.ImageIO;


// Only responsibility: turn a model name into an image

public class ImageLoader {

    public static BufferedImage load(String modelName) {
        String path = "pics/" + modelName + ".jpg";
        try (InputStream in = ImageLoader.class.getResourceAsStream(path)) {
            if (in == null) {
                System.err.println("Image not found: " + path);
                return null;
            }
            return ImageIO.read(in);
        } catch (IOException e) {
            System.err.println("Error loading image: " + path);
            e.printStackTrace();
            return null;
        }
    }
}
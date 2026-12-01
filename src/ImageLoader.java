import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

/**
 * Utility class for loading car images from the pics folder.
 * Image path is built from the model name: pics/<modelName>.jpg
 */
public class ImageLoader {

    /**
     * Loads a car image from the pics folder based on the model name.
     * Expected path format: pics/<modelName>.jpg
     *
     * @param modelName the car model name (e.g., "Volvo240", "Saab95")
     * @return BufferedImage the loaded car image, or null if not found
     */
    public static BufferedImage load(String modelName) {
        String path = "pics/" + modelName + ".jpg";
        try {
            return ImageIO.read(new File(path));
        } catch (IOException e) {
            System.err.println("Error loading image: " + path);
            e.printStackTrace();
            return null;
        }
    }
}
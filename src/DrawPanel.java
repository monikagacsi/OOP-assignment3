import java.awt.*;
import javax.swing.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

//drawing area, remembers cars and the position per car and paints them


public class DrawPanel extends JPanel {
    private final ArrayList<BufferedImage> carImages = new ArrayList<>();
    private final ArrayList<Point> carPoints = new ArrayList<>();

    public DrawPanel(int x, int y) {
        setDoubleBuffered(true);
        setPreferredSize(new Dimension(x, y));
        setBackground(Color.green);
    }

    public void addCar(String modelName, int x, int y) {
        carImages.add(ImageLoader.load(modelName));
        carPoints.add(new Point(x, y));
    }

    void moveit(int index, int x, int y) {
        carPoints.get(index).setLocation(x, y);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int i = 0; i < carImages.size(); i++) {
            BufferedImage image = carImages.get(i);
            if (image != null) { // image failed to load
                g.drawImage(image, carPoints.get(i).x, carPoints.get(i).y, null);
            }
        }
    }
}

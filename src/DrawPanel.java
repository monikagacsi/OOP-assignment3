import java.awt.*;
import javax.swing.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

//drawing area, remembers cars and the position per car and paints them

public class DrawPanel extends JPanel {
    private final ArrayList<BufferedImage> carImages = new ArrayList<>();
    private List<Car> cars = List.of();

    public DrawPanel(int x, int y) {
        setDoubleBuffered(true);
        setPreferredSize(new Dimension(x, y));
        setBackground(Color.green);
    }

    public void setCars(List<Car> newCars) {
        boolean carsChanged = cars.size() != newCars.size();

        if (!carsChanged) {
            for (int i = 0; i < cars.size(); i++) {
                if (cars.get(i) != newCars.get(i)) {
                    carsChanged = true;
                    break;
                }
            }
        }

        cars = List.copyOf(newCars);

        if (carsChanged) {
            carImages.clear();

            for (Car car : cars) {
                carImages.add(ImageLoader.load(car.getModelName()));
            }
        }

        repaint();
    }


    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int i = 0; i < carImages.size(); i++) {
            BufferedImage image = carImages.get(i);
            Car car = cars.get(i);

            if (image != null) { // image failed to load
                int x = (int) Math.round(car.getX());
                int y = (int) Math.round(car.getY());

                g.drawImage(image, x, y, null);
            }
        }
    }
}

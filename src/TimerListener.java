import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.Timer;

// manages timer, every tick moves the cars (controller) and then updates the view

public class TimerListener implements ActionListener {
    // 50 ms delay = 20 updates per second
    private final int delay = 50;
    private final Timer timer = new Timer(delay, this);

    private final CarController controller;
    private final CarView view;

    public TimerListener(CarController controller, CarView view) {
        this.controller = controller;
        this.view = view;
    }

    public void startTimer() {
        timer.start();
    }

    void update() {
        controller.move();
        List<Car> cars = controller.getCars();
        for (int i = 0; i < cars.size(); i++) {
            Car car = cars.get(i);
            view.updateCar(i, (int) Math.round(car.getX()), (int) Math.round(car.getY()));
        }
        view.refresh();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        update();
    }

    }   
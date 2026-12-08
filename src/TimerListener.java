import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;

// manages timer, every tick moves the cars (controller) and then updates the view

public class TimerListener implements ActionListener {
    // 50 ms delay = 20 updates per second
    private final int delay = 50;
    private final Timer timer = new Timer(delay, this);

    private final CarController controller;

    public TimerListener(CarController controller) {
        this.controller = controller;
    }

    public void startTimer() {
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        controller.move();
    }
    }   
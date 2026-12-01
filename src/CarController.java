import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in a appropriate manner by
 * modifying the model state and the updating the view.
 */

public class CarController implements Movable, Turbo {
    private CarView frame;
    private ArrayList<Car> cars = new ArrayList<>();

    public CarController() {
        this.cars = new ArrayList<>();
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    public void setView(CarView view) {
        this.frame = view;
    }

    public void startTimer() {
    }

    /* Each step, the TimerListener moves all cars in the list and tells the
     * view to update its images. TODO Change this method to your needs.
     */
    private void checkBoundary(Car car) {
        double x = car.getX();
        double y = car.getY();
        if (x < 0 || x > 760 || y < 0 || y > 500) {
            car.stopEngine();
            car.setPosition(Math.max(0, Math.min(x, 700)), Math.max(0, Math.min(y, 500)));
            car.turnRight();
            car.turnRight();
            car.startEngine();
        }
    }

    public void update() {
        for (int i = 0; i < cars.size(); i++) {
            Car car = cars.get(i);
            car.move();
            checkBoundary(car);
            int x = (int) Math.round(car.getX());
            int y = (int) Math.round(car.getY());
            if (frame != null && frame.drawPanel != null) {
                frame.drawPanel.moveit(i, x, y);
                frame.drawPanel.revalidate();
                frame.drawPanel.repaint();
            }
        }
    }

    public void move() {
        for (Car car : cars) {
            car.move();
        }
    }

    public void forEachCar(Runnable action) {
        for (Car car : cars) {
            action.run();
        }
    }
    @Override 
    void gas(double amount) {
        double gas = ((double) amount) / 100;
        for (Car car : cars) {
            car.gas(gas);
        }
    }
    void brake(int amount) {
        double brake = ((double) amount) / 100;
        for (Car car : cars) {
            car.brake(brake);
        }
    }
    @Override 
    void turnLeft() {
        for (Car car : cars) {
            car.turnLeft();
        }
    }
    @Override 
    void turnRight() {
        for (Car car : cars) {
            car.turnRight();
        }
    }
    @Override 
    void startEngine(){
        for (Car car : cars) {
            car.startEngine();
        }
    }
    @Override 
    void stopEngine(){
        for (Car car : cars) {
            car.stopEngine();
        }
    }
    void setTurboOn(){
        for (Car car: cars) {
            if (car instanceof Saab95) {
                ((Saab95) car).setTurboOn();
            }
        }
    }
    void setTurboOff(){
        for (Car car:cars) {
            if (car instanceof Saab95) {
                ((Saab95) car).setTurboOff();
            }
        }
    }
}

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;

public class CarModel  {
    private static final int MAX_CARS = 10;

    private final ArrayList<Car> cars = new ArrayList<>();
    private final List<CarObserver> observers = new ArrayList<>();

    public boolean addCar(Car car) {
        if (car == null || cars.size() >= MAX_CARS) {
            return false;
        }
        cars.add(car);
        notifyObservers();
        return true;
    }

    public boolean removeCar(Car car) {
        boolean removed = cars.remove(car);
        if (removed) {
            notifyObservers();
        }
        return removed;
    }

    public List<Car> getCars(){
        return Collections.unmodifiableList(cars);
        // We want other classes to read the list, but not directly modify it
    }

    public int getCarCount() {
        return cars.size();
    }

    // Observer management
    public void addObserver(CarObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }
    public void removeObserver(CarObserver observer) {
        observers.remove(observer);
    }
    public void notifyObservers() {
        for (CarObserver observer : observers) {
            observer.update();
        }
    }
    // Boundary and movement handling
    private static final double MAX_X = 700;
    private static final double MAX_Y = 500;

    public void moveCars() {
        for (Car car : cars) {
            car.move();
            checkBoundary(car);
        }
        notifyObservers();
    }

    private void checkBoundary(Car car) {
        double x = car.getX();
        double y = car.getY();
        if (x < 0 || x > MAX_X || y < 0 || y > MAX_Y) {
            car.stopEngine();
            car.setPosition(
                    Math.max(0, Math.min(x, MAX_X)),
                    Math.max(0, Math.min(y, MAX_Y)));
            car.turnRight();
            car.turnRight();
            car.startEngine();
        }
    }

    public void gas(double amount) {
        for (Car car : cars) { car.gas(amount); }
    }

    public void brake(double amount) {
        for (Car car : cars) { car.brake(amount); }
    }

    public void turnLeft() {
        for (Car car : cars) { car.turnLeft(); }
    }

    public void turnRight() {
        for (Car car : cars) { car.turnRight(); }
    }

    public void startEngine() {
        for (Car car : cars) { car.startEngine(); }
    }

    public void stopEngine() {
        for (Car car : cars) { car.stopEngine(); }
    }

    // Turbo: only cars implementing Turbo can use it
    public void setTurboOn() {
        for (Car car : cars) {
            if (car instanceof Turbo turbo) { turbo.setTurboOn(); }
        }
    }

    public void setTurboOff() {
        for (Car car : cars) {
            if (car instanceof Turbo turbo) { turbo.setTurboOff(); }
        }
    }
}

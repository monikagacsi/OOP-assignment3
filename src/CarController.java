import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;

//Controls all cars

public class CarController implements Movable,Turbo{
    private static final double MAX_X = 700;
    private static final double MAX_Y = 500;

    private final ArrayList<Car> cars = new ArrayList<>();

    public void addCar(Car car) { cars.add(car); }

    public List<Car> getCars() { return Collections.unmodifiableList(cars); }

    private void forEachCar(Consumer<Car> action) {
        for (Car car : cars) {
            action.accept(car);
        }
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

    @Override
    public void move() {
        forEachCar(car -> {
            car.move();
            checkBoundary(car);
        });
    }

    @Override
    public void gas(double amount) { forEachCar(car -> car.gas(amount)); }

    @Override
    public void brake(double amount) { forEachCar(car -> car.brake(amount)); }

    @Override
    public void turnLeft() { forEachCar(Car::turnLeft); }

    @Override
    public void turnRight() { forEachCar(Car::turnRight); }

    @Override
    public void startEngine() { forEachCar(Car::startEngine); }

    @Override
    public void stopEngine() { forEachCar(Car::stopEngine); }

    @Override
    public void setTurboOn() {
        forEachCar(car -> {
            if (car instanceof Turbo turbo) turbo.setTurboOn();
        });
    }

    @Override
    public void setTurboOff() {
        forEachCar(car -> {
            if (car instanceof Turbo turbo) turbo.setTurboOff();
        });
    }
}


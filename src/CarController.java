public class CarController implements Movable,Turbo{
    private final CarModel model;

    public CarController(CarModel model) {
        this.model = model;
    }

    @Override
    public void move() { model.moveCars(); }

    @Override
    public void gas(double amount) { model.gas(amount); }

    @Override
    public void brake(double amount) { model.brake(amount); }

    @Override
    public void turnLeft() { model.turnLeft(); }

    @Override
    public void turnRight() { model.turnRight(); }

    @Override
    public void startEngine() { model.startEngine(); }

    @Override
    public void stopEngine() { model.stopEngine(); }

    @Override
    public void setTurboOn() { model.setTurboOn(); }

    @Override
    public void setTurboOff() { model.setTurboOff(); }
}


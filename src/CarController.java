public class CarController implements ViewListener{
    private final CarModel model;
    private final CarFactory factory;

    public CarController(CarModel model, CarFactory factory) {
        this.model = model;
        this.factory = factory;

    }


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

    @Override
    public void addCar(String type) { model.addCarAtStart(factory.create(type)); }

    @Override
    public void removeCar(String type) { model.removeLastCarOfType(type); }
}


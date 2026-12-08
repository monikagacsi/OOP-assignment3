import java.awt.Dimension;
void main() {

    CarFactory factory = new CarFactory();
    CarModel model = new CarModel();
    CarController cc = new CarController(model, factory);

    Car volvo = factory.create("Volvo240");
    Car saab = factory.create("Saab95");
    saab.setPosition(200, 0);
    model.addCar(volvo);
    model.addCar(saab);


    CarView view = new CarView("CarSim 1.0", cc, model, factory.types());
    model.addObserver(view);


    new TimerListener(cc).startTimer();
}

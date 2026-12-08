void main() {
    // Instance of this class
    CarModel model = new CarModel();
    CarController cc = new CarController(model);

    Volvo240 volvo = new Volvo240();
    Saab95 saab = new Saab95();
    saab.setPosition(200, 0);
    model.addCar(volvo);
    model.addCar(saab);

    // The view receives the interfaces for car controls
    // and the model for observing and displaying car state.
    CarView view = new CarView("CarSim 1.0", cc, cc, model);
    model.addObserver(view);

    new TimerListener(cc).startTimer();
}

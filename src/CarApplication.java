void main() {
    // Instance of this class
    CarController cc = new CarController();

    Volvo240 volvo = new Volvo240();
    Saab95 saab = new Saab95();
    saab.setPosition(200, 0);
    cc.addCar(volvo);
    cc.addCar(saab);

    // The view only gets the interfaces it needs (Movable and Turbo)
    CarView view = new CarView("CarSim 1.0", cc, cc);
    for (Car car : cc.getCars()) {
        view.addCar(car.getModelName(), (int) car.getX(), (int) car.getY());
    }

    new TimerListener(cc, view).startTimer();
}

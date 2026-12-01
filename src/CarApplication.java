void main() {
    // Create the controller
    CarController cc = new CarController();

    // Create the view with the controller as both arguments
    CarView cv = new CarView("CarSim 1.0", cc);
    cc.setView(cv);

    // Add cars in the same order to both the controller and the view
    cc.addCar(new Volvo240());
    cv.addCar(new Volvo240());

    Saab95 saab = new Saab95();
    saab.setPosition(200, 0);
    cc.addCar(saab);
    cv.addCar(saab);

    cc.startTimer();
}
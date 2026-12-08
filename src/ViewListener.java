public interface ViewListener {
    void gas(double amount);
    void brake(double amount);
    void turnLeft();
    void turnRight();
    void startEngine();
    void stopEngine();
    void setTurboOn();
    void setTurboOff();
    void addCar(String type);
    void removeCar(String type);
}

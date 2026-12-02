import java.awt.*;

/*
superclass for all class, holds shared methods and attributes. The subclasses (Saab and Volvo) ony change what is specific for them.
 */

public abstract class Car implements Movable{
        private  int nrDoors;
        private  double enginePower;
        private Color color;
        private  String modelName;
        private double currentSpeed;
        private double x;
        private double y;
        private Direction direction = Direction.NORTH; //using the enum here
    

    
    public Car(int nrDoors, Color color, double enginePower, String modelName){
        this.nrDoors = nrDoors;
        this.enginePower = enginePower;
        this.color = color;
        this.modelName = modelName;
        this.currentSpeed = 0;
        this.x = 0;
        this.y = 0;
        }

    public int getNrDoors() {
        return nrDoors;
    }
    public void setNrDoors(int nrDoors) {
        this.nrDoors = nrDoors;
    }
    public double getEnginePower() {
        return enginePower;
    }
    public void setEnginePower(double enginePower) {
        this.enginePower = enginePower;
    }
    public Color getColor() { return color;}
    public void setColor(Color clr) {
        color = clr;
    }

    public String getModelName() { return modelName; }
    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public double getCurrentSpeed(){
     return currentSpeed;
    }
    //speed is always between 0 and enginePower
    public void setCurrentSpeed(double speed){
        currentSpeed = Math.max(0, Math.min(speed, enginePower));}


    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    @Override
    public void startEngine() { setCurrentSpeed(0.1); }

    @Override
    public void stopEngine() { setCurrentSpeed(0); }

    public double getX() { return x;}
    public double getY() { return y;}
    public Direction getDirection() { return direction; }

    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }


    protected abstract double speedFactor();
    public void incrementSpeed(double amount) {
        setCurrentSpeed(currentSpeed + speedFactor() * amount);
    }
    public void decrementSpeed(double amount) {
        setCurrentSpeed(currentSpeed - speedFactor() * amount);
    }
    //must be in 0..1, anything else is ignored
    @Override
    public void gas(double amount) {
        if (amount < 0 || amount > 1) {amount = 0;}
        incrementSpeed(amount);
    }
    //must be in 0..1, anything else is ignored
    @Override
    public void brake(double amount) {
        if (amount < 0 || amount >1) {amount = 0;}
            decrementSpeed(amount);
    }

    @Override
    public void move() {
        x += direction.dx() * currentSpeed;
        y += direction.dy() * currentSpeed;
    }

    @Override
    public void turnLeft() { direction = direction.left(); }

    @Override
    public void turnRight() { direction = direction.right(); }
    }

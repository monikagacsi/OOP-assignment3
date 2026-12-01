import java.awt.*;

public abstract class Car implements Movable{
        private final int nrDoors;
        private final double enginePower;
        private Color color;
        private final String modelName;
        private double currentSpeed;
        private double x;
        private double y;
        private Direction direction = Direction.NORTH;
    

    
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
    public double getEnginePower() {
        return enginePower;
    }
    public Color getColor() {
        return color;
    }
    public void setColor(Color clr) {
        color = clr;
    }
    public String getModelName() { return modelName; }
    public double getCurrentSpeed(){
     return currentSpeed;
    }
    public void setCurrentSpeed(double speed){
        if (speed < 0) {currentSpeed = 0;}
        else if (speed > enginePower) {currentSpeed = enginePower;}
        else {currentSpeed = speed;}
    }
    public void startEngine() {
        currentSpeed = 0.1;
    }
    public void stopEngine(){
            currentSpeed = 0;
        }
    public double getX() { return x;}
    public double getY() { return y;}
    public Direction getDirection() { return direction;}
    public void setPosition(double x, double y) {this.x = x; this.y =y;}


    protected abstract double speedFactor();
    public void incrementSpeed(double amount) {
        currentSpeed = getCurrentSpeed() + speedFactor() * amount;
        if (currentSpeed > enginePower) {currentSpeed = enginePower;}
    }
    public void decrementSpeed(double amount) {
        currentSpeed = getCurrentSpeed() - speedFactor() * amount;
        if (currentSpeed < 0) {currentSpeed = 0;}
    }
    public void gas(double amount) {
        if (amount < 0 || amount > 1) {amount = 0;}
        incrementSpeed(amount);
    }
    public void brake(double amount) {
        if (amount < 0 || amount >1) {amount = 0;}
            decrementSpeed(amount);
    }

    @Override
    public void move(){
        switch (direction){
                case Direction.NORTH:
                x += currentSpeed;
                y -= currentSpeed;
                break;
                case Direction.SOUTH:
                y -= currentSpeed;
                break;
                case Direction.WEST:
                x -= currentSpeed;
                break;
                case Direction.EAST:
                x += currentSpeed;
                break; 
        }
    }

    @Override 
    public void turnLeft(){
        switch (direction){
            case Direction.NORTH:
            direction = direction.left();
            break;
            case Direction.SOUTH:
            direction = Direction.EAST;
            break;
            case Direction.EAST:
            direction = Direction.NORTH;
            break;
        }
    }
    
    @Override 
    public void turnRight(){
        switch (direction){
            case Direction.NORTH:
            direction = Direction.EAST;
            break;
            case Direction.EAST:
            direction = Direction.SOUTH;
            break;
            case Direction.SOUTH:
            direction = Direction.WEST;
            break;
            case Direction.WEST:
            direction = Direction.NORTH;
            break;
        }
    }
    }

import java.awt.*;


public interface Movable {

public void move();
public void turnLeft();
public void turnRight();
public void gas(double amount);
public void brake(double amount);
public void startEngine();
public void stopEngine();
}

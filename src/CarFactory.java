import java.util.List;

public class CarFactory {

    public Car create(String type) {
        switch (type) {
            case "Volvo240": return new Volvo240();
            case "Saab95":   return new Saab95();
            default: throw new IllegalArgumentException("Unknown car type: " + type);
        }
    }

    public List<String> types() {
        return List.of("Volvo240", "Saab95");
    }
}

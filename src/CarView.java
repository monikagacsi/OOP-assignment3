import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CarView extends JFrame implements CarObserver {
    public static final int X = 800;
    public static final int Y = 800;
    private static final int FLEET_HEIGHT = 50;

    private final ViewListener listener;
    private final CarModel model;
    private final List<String> carTypes;

    private final DrawPanel drawPanel = new DrawPanel(X, Y - 240);

    private final JPanel controlPanel = new JPanel();
    private final JPanel gasPanel = new JPanel();
    private final JPanel fleetPanel = new JPanel();

    private int gasAmount = 50;
    private int brakeAmount = 50;
    private final JSpinner gasSpinner = createSpinner(gasAmount);
    private final JSpinner brakeSpinner = createSpinner(brakeAmount);

    JLabel gasLabel = new JLabel("Amount of gas");
    JLabel brakeLabel = new JLabel("Amount of brake");

    JButton gasButton = new JButton("Gas");
    JButton brakeButton = new JButton("Brake");
    JButton leftButton = new JButton("← Turn left ←");
    JButton rightButton = new JButton("→ Turn right →");
    JButton turboOnButton = new JButton("Saab Turbo on");
    JButton turboOffButton = new JButton("Saab Turbo off");

    JButton startButton = new JButton("Start all cars");
    JButton stopButton = new JButton("Stop all cars");

    // add/remove car, one set per car type
    private final Map<String, JLabel> countLabels = new HashMap<>();
    private final Map<String, JButton> addCarButtons = new HashMap<>();
    private final Map<String, JButton> removeCarButtons = new HashMap<>();

    // constructor
    public CarView(String framename, ViewListener listener, CarModel model, List<String> carTypes) {
        super(framename);
        this.listener = listener;
        this.model = model;
        this.carTypes = carTypes;

        initComponents();
        carsChanged();
    }

    @Override
    public void carsChanged() {
        drawPanel.setCars(model.getCars());

        for (String type : carTypes) {
            countLabels.get(type).setText(type + ": " + model.countOfType(type));
            addCarButtons.get(type).setEnabled(model.canAddCar());
            removeCarButtons.get(type).setEnabled(model.canRemoveCar(type));
        }
    }

    private void initComponents() {
        initLayout();
        initListeners();
        initWindow();
    }

    private void initLayout() {
        setPreferredSize(new Dimension(X, Y + FLEET_HEIGHT));
        setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));

        add(drawPanel);

        gasPanel.setLayout(new GridLayout(4, 1));

        gasPanel.add(gasLabel);
        gasPanel.add(gasSpinner);
        gasPanel.add(brakeLabel);
        gasPanel.add(brakeSpinner);
        add(gasPanel);

        controlPanel.setLayout(new GridLayout(2, 4));

        controlPanel.add(gasButton, 0);
        controlPanel.add(turboOnButton, 1);
        controlPanel.add(brakeButton, 2);
        controlPanel.add(turboOffButton, 3);
        controlPanel.add(leftButton, 4);
        controlPanel.add(rightButton, 5);
        controlPanel.setPreferredSize(new Dimension((X / 2) + 4, 200));
        add(controlPanel);
        controlPanel.setBackground(Color.CYAN);

        startButton.setBackground(Color.blue);
        startButton.setForeground(Color.green);
        startButton.setPreferredSize(new Dimension(X / 5 - 15, 200));
        add(startButton);

        stopButton.setBackground(Color.red);
        stopButton.setForeground(Color.black);
        stopButton.setPreferredSize(new Dimension(X / 5 - 15, 200));
        add(stopButton);

        fleetPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 5));
        fleetPanel.setPreferredSize(new Dimension(X, FLEET_HEIGHT));
        for (String type : carTypes) {
            JLabel label = new JLabel(type);
            JButton addButton = new JButton("Add");
            JButton removeButton = new JButton("Remove");
            countLabels.put(type, label);
            addCarButtons.put(type, addButton);
            removeCarButtons.put(type, removeButton);

            fleetPanel.add(label);
            fleetPanel.add(addButton);
            fleetPanel.add(removeButton);
        }
        add(fleetPanel);
    }

    private JSpinner createSpinner(int initial) {
        return new JSpinner(new SpinnerNumberModel(initial, 0, 100, 1));
    }

    private void initListeners() {
        gasSpinner.addChangeListener(e -> gasAmount = (int) gasSpinner.getValue());
        brakeSpinner.addChangeListener(e -> brakeAmount = (int) brakeSpinner.getValue());

        //spinner has values 0-100
        gasButton.addActionListener(e -> listener.gas(gasAmount / 100.0));
        brakeButton.addActionListener(e -> listener.brake(brakeAmount / 100.0));
        leftButton.addActionListener(e -> listener.turnLeft());
        rightButton.addActionListener(e -> listener.turnRight());
        startButton.addActionListener(e -> listener.startEngine());
        stopButton.addActionListener(e -> listener.stopEngine());

        turboOnButton.addActionListener(e -> listener.setTurboOn());
        turboOffButton.addActionListener(e -> listener.setTurboOff());

        for (String type : carTypes) {
            addCarButtons.get(type).addActionListener(e -> listener.addCar(type));
            removeCarButtons.get(type).addActionListener(e -> listener.removeCar(type));
        }
    }

    private void initWindow() {
        pack();
        setLocationRelativeTo(null); // centres on screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}
import javax.swing.*;
import java.awt.*;
import java.util.List;

/*
 The window of the MVC pattern: draw panel, spinners and buttons.
  depends on the Movable and Turbo interfaces, and observes CarModel for updates
 */

public class CarView extends JFrame implements CarObserver {
    public static final int X = 800;
    public static final int Y = 800;

    private final Movable movable;
    private final Turbo turbo;
    private final CarModel model;

    private final DrawPanel drawPanel = new DrawPanel(X, Y - 240);

    private final JPanel controlPanel = new JPanel();
    private final JPanel gasPanel = new JPanel();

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

    // constructor
    public CarView(String framename, Movable movable, Turbo turbo, CarModel model) {
        super(framename);
        this.movable = movable;
        this.turbo = turbo;
        this.model = model;

        initComponents();
        update();
    }

    @Override
    public void update() {
        List<Car> cars = model.getCars();
        drawPanel.setCars(cars);
    }

    private void initComponents() {
        initLayout();
        initListeners();
        initWindow();
    }

    private void initLayout() {
        setPreferredSize(new Dimension(X, Y));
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
    }

    private JSpinner createSpinner(int initial) {
        return new JSpinner(new SpinnerNumberModel(initial, 0, 100, 1));
    }

    private void initListeners() {
        gasSpinner.addChangeListener(e -> gasAmount = (int) gasSpinner.getValue());
        brakeSpinner.addChangeListener(e -> brakeAmount = (int) brakeSpinner.getValue());

        //spinner has values 0-100
        gasButton.addActionListener(e -> movable.gas(gasAmount / 100.0));
        brakeButton.addActionListener(e -> movable.brake(brakeAmount / 100.0));
        leftButton.addActionListener(e -> movable.turnLeft());
        rightButton.addActionListener(e -> movable.turnRight());
        startButton.addActionListener(e -> movable.startEngine());
        stopButton.addActionListener(e -> movable.stopEngine());

        turboOnButton.addActionListener(e -> turbo.setTurboOn());
        turboOffButton.addActionListener(e -> turbo.setTurboOff());
    }

    private void initWindow() {
        pack();
        setLocationRelativeTo(null); // centres on screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}
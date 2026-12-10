import javax.swing.Timer;
import java.awt.event.ActionListener;

void main() {
    // The delay (ms) corresponds to 20 updates/second (hz)
    final int delay = 50;
    // The timer is started with a listener (see below) that executes the statements
    // each step between delays.

    // Instance of this class
    CarEnvironment environment = new CarEnvironment();
    environment.addCar(CarFactory.createVolvo240());
    environment.addCar(CarFactory.createSaab95());

    // Start a new view and send a reference to the controller
    CarController cc = new CarController(environment);
    CarView frame = new CarView("CarSim 1.0", cc);
    environment.addObserver(frame.drawPanel);
    Timer timer = new Timer(delay, e -> environment.update());
    timer.start();
}
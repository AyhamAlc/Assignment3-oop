import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in a appropriate manner by
 * modifying the model state and the updating the view.
 */

public class CarController {
    // The delay (ms) corresponds to 20 updates/second (hz)
    private final int delay = 50;
    // The timer is started with a listener (see below) that executes the statements
    // each step between delays.
    private Timer timer = new Timer(delay, new TimerListener());
    private CarEnvironment environment;
    public CarController(CarEnvironment environment){
        this.environment = environment;
    }
    // The frame that represents this instance View of the MVC pattern
    CarView frame;

    public void startTimer() {
        this.timer.start();
    }

    private class TimerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            environment.update();
            for (Car car : environment.getCars()) {
                int x = (int) Math.round(car.getPosX());
                int y = (int) Math.round(car.getPosY());

                frame.drawPanel.moveit(car, x, y);
                // repaint() calls the paintComponent method of the panel
                frame.drawPanel.revalidate();
                frame.drawPanel.repaint();
            }
        }
    }

    void gas(int amount) {
        double gas = ((double) amount) / 100;
        for (Car car : environment.getCars()) {
            car.gas(gas);
        }
    }

    void brake(int amount){
        double brake = ((double) amount /100);
        for (Car car : environment.getCars()) {
            car.brake(brake);
        }
    }

    void turnLeft(){
        for (Car car : environment.getCars()){
            car.turnLeft();
        }
    }

    void turnRight(){
        for (Car car : environment.getCars()){
            car.turnRight();
        }
    }

    void startAllCars(){
        for (Car car : environment.getCars()){
            car.startEngine();
        }
    }

    void stopAllCars(){
        for (Car car : environment.getCars()){
            car.stopEngine();
        }
    }

    void turboOn(){
        for (Car car : environment.getCars()){
            if(car instanceof Turbo turbo){
                turbo.setTurboOn();
            }
        }
    }

    void turboOff(){
        for (Car car : environment.getCars()){
            if(car instanceof Turbo turbo){
                turbo.setTurboOff();
            }
        }
    }
}
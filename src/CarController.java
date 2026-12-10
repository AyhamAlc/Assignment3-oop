import javax.swing.*;

public class CarController {

    private CarEnvironment environment;
    public CarController(CarEnvironment environment){
        this.environment = environment;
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
    void addCar(){
        Car car = Math.random() < 0.5 ? new Volvo240() : new Saab95();
        car.setPosition(Math.random() * 700, Math.random() * 500);
        environment.addCar(car);
    }

    void removeCar(){
        environment.removeCar();
    }
}

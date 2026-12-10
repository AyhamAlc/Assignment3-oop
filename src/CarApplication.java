void main() {
    // Instance of this class
    CarEnvironment environment = new CarEnvironment();
    environment.addCar(new Volvo240());
    Saab95 saab = new Saab95();
    saab.setPosition(685.0, 00.0);
    environment.addCar(saab);

    // Start a new view and send a reference to the controller
    CarController cc = new CarController(environment);
    cc.frame = new CarView("CarSim 1.0", cc);
    cc.startTimer();
}
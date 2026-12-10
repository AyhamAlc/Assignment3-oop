import java.util.ArrayList;
import java.util.List;


public class CarEnvironment {
    private final int maxX = 800 - 100;
    private final int maxY = (800 - 240) -60;
    private List<CarObserver> observers = new ArrayList<>();


    void addObserver(CarObserver observer){
        observers.add(observer);
    }

    void removeObserver(CarObserver observer){
        observers.remove(observer);
    }

    private void notifyObservers(){
        for (CarObserver observer : observers){
            observer.actOnCarsChanged(cars);
        }
    }

    private ArrayList<Car> cars = new ArrayList<>();
    private static final int MAX_CARS = 10;

    ArrayList<Car> getCars(){
        return cars;
    }
    void addCar(Car car){
        if (cars.size() < MAX_CARS) {
            cars.add(car);
        }
    }

    void removeCar(){
        if (!cars.isEmpty()) {
            cars.remove(cars.size() - 1);
        }
    }

    void update(){
        // Stay within field
        for (Car car : cars) {
            car.move();
            int x = (int) Math.round(car.getPosX());
            int y = (int) Math.round(car.getPosY());
            if( x < 0 || x > maxX || y < 0 || y > maxY){
                // Clamp makes it so that if value is below min (value, min, max) it returns min, if above max returns max
                car.setPosition(Math.clamp(x, 0, maxX), Math.clamp(y, 0, maxY));
                //we turn left twice to turn 180 degrees, could also use turn right
                car.stopEngine();
                car.turnLeft();
                car.turnLeft();
                car.startEngine();
            }
        }
        notifyObservers();
    }

}

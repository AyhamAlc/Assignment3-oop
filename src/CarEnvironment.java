import java.util.ArrayList;

public class CarEnvironment {
    private final int maxX = 800 - 100;
    private final int maxY = (800 - 240) -60;

    private ArrayList<Car> cars = new ArrayList<>();
    ArrayList<Car> getCars(){
        return cars;
    }
    void addCar(Car car){
        cars.add(car);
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
    }

}

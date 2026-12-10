import java.util.List;

public interface CarObserver {
    void actOnCarsChanged(List<Car> cars);
}

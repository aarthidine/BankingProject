
import java.util.ArrayList;
import java.util.List;

public class Cardealer {
    public List<Car> getCarList() {
        List<Car> carList = new ArrayList<>();

        Car indianCar1 = new Indiancar("Punch", "Tata", 1000000);
        Foreigncar foreignCar1 = new Foreigncar("Spectre", "Rolls", 99999999);
        Car adapter = new Foriegnadapter(foreignCar1);

        carList.add(indianCar1);
        carList.add(adapter);

        return carList;
    }

}

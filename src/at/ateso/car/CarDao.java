package at.ateso.car;

import at.ateso.Engine;

public class CarDao {
    private static final Car[] cars;

    static {
        cars = new Car[]{
                new Car(202501, 89.00, "TESLA", true),
                new Car(202502, 50.00, "AUDI", false),
                new Car(202503, 77.00, "MERCEDES", false)
        };
    }

    public Car[] getAllCars(){
        return cars;
    }

}

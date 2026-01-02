package at.ateso.car;

import at.ateso.Engine;

public class CarDao {
    private static final Car[] cars;

    static {
        cars = new Car[]{
                new Car(202501, "VW Tiguan", Engine.DIESEL),
                new Car(202502, "Porsche Panamera", Engine.PETROL),
                new Car(202503, "Tesla Model 3", Engine.ELECTRIC)
        };
    }

    public Car[] getAllCars(){
        return cars;
    }

}

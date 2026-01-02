package at.ateso.car;

import at.ateso.Engine;

import java.util.Objects;

public class Car {
    private int regNumber;
    private String name;
    private Engine engine;

    public Car(int regNumber, String name, Engine engine){
        this.regNumber = regNumber;
        this.name = name;
        this.engine = engine;
    }

    public int getRegNumber() {
        return regNumber;
    }

    public void setRegNumber(int regNumber) {
        this.regNumber = regNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return regNumber == car.regNumber && Objects.equals(name, car.name) && engine == car.engine;
    }

    @Override
    public int hashCode() {
        return Objects.hash(regNumber, name, engine);
    }

}

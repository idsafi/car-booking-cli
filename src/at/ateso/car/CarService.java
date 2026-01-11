package at.ateso.car;

import at.ateso.Engine;

import java.util.Arrays;
import java.util.Objects;

public class CarService {
    private int totalRentedCars = 0;
    private Car[] rentableCars;
    private Car[] rentedCars;

    public CarService(){
        CarDao carDao = new CarDao();
        rentableCars = carDao.getAllCars();
        rentedCars = new Car[rentableCars.length];
    }

    //check if car is available
    public boolean isCarAvailable(int regNumber){
        for (int i = 0; i < rentableCars.length; i++) {
            if(rentableCars[i] != null && rentableCars[i].getRegNumber() == regNumber){
                return true;
            }
        }
        return false;
    }

    public void carIsRented(int regNumber){
        for (int i = 0; i < rentableCars.length; i++) {
            if(rentableCars[i] != null && rentableCars[i].getRegNumber() == regNumber){
                for (int j = 0; j < rentedCars.length; j++) {
                    if(rentedCars[j] == null){
                        rentedCars[j] = rentableCars[i];
                        totalRentedCars++;
                        break;
                    }
                }
                rentableCars[i] = null;
            }
        }
    }

    public Car returnCar(int regNumber){
        for (int i = 0; i < rentableCars.length; i++) {
            if(rentableCars[i] != null && rentableCars[i].getRegNumber() == regNumber){
                return rentableCars[i];
            }
        }
        return null;
    }

    public Car[] getRentableCars(){
        return rentableCars;
    }

    public Car[] getRentedCars(){
        return rentedCars;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CarService that = (CarService) o;
        return totalRentedCars == that.totalRentedCars && Objects.deepEquals(rentableCars, that.rentableCars) && Objects.deepEquals(rentedCars, that.rentedCars);
    }

    @Override
    public int hashCode() {
        return Objects.hash(totalRentedCars, Arrays.hashCode(rentableCars), Arrays.hashCode(rentedCars));
    }
}

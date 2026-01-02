package at.ateso.car;

import java.util.Arrays;
import java.util.Objects;

public class CarService {
    int mask = (1 << 3) - 1;
    private Car[] inventory = new Car[mask + 1];
    int counter = 0;
    private Car[] rentableCars;
    private Car[] rentedCars;

    public CarService(){
        rentableCars = new Car[inventory.length];
        rentedCars = new Car[inventory.length];
    }

    //add car to inventory
    public void addCar(Car car){
        if(car != null){
            for (int i = 0; i < inventory.length; i++) {
                if(inventory[i] == null){
                    inventory[i] = car;
                    counter++;
                    break;
                }
            }
        }
    }

    //remove car from inventory
    public void removeCar(Car car){
        if(car != null){
            for (int i = 0; i < inventory.length; i++) {
                if(inventory[i].equals(car)){
                    inventory[i] = null;
                    counter--;
                    break;
                }
            }
        }
    }

    //add to rentable cars
    public void addToRentable(Car car){
        if(car != null){
            for (int i = 0; i < rentableCars.length; i++) {
                if(rentableCars[i] == null){
                    rentableCars[i] = car;
                    break;
                }
            }
        }
    }

    //remove from rentable cars
    public void removeFromRentable(Car car){
        if(car != null){
            for (int i = 0; i < rentableCars.length; i++) {
                if(rentableCars[i].equals(car)){
                    rentableCars[i] = null;
                    break;
                }
            }
        }
    }

    //rent a car
    public boolean isCarRentable(String carName){
        //check if name is empty
        if(!carName.isEmpty()){
            //check if car is rentable
            for (int i = 0; i < rentableCars.length; i++) {
                if(rentableCars[i] != null && rentableCars[i].getName().equals(carName)){
                    //car is rentable
                    //mark car as rented
                    for (int j = 0; j < rentedCars.length; j++) {
                        if(rentedCars[j] == null){
                            rentedCars[j] = rentableCars[i];
                            break;
                        }
                    }
                    rentableCars[i] = null;
                    return true;
                }
            }
        }
        return false;
    }

    //return the rented car
    public boolean isCarRented(String carName){
        //check if name is empty
        if(!carName.isEmpty()){
            //check if car is rented
            for (int i = 0; i < rentedCars.length; i++) {
                if(rentedCars[i] != null && rentedCars[i].getName().equals(carName)){
                    //car is rented
                    //mark car as returned
                    for (int j = 0; j < rentableCars.length; j++) {
                        if(rentableCars[j] == null){
                            rentableCars[j] = rentedCars[i];
                            break;
                        }
                    }
                    rentedCars[i] = null;
                    return true;
                }
            }
        }
        return false;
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
        return mask == that.mask && counter == that.counter && Objects.deepEquals(inventory, that.inventory) && Objects.deepEquals(rentableCars, that.rentableCars) && Objects.deepEquals(rentedCars, that.rentedCars);
    }

    @Override
    public int hashCode() {
        return Objects.hash(mask, Arrays.hashCode(inventory), counter, Arrays.hashCode(rentableCars), Arrays.hashCode(rentedCars));
    }
}

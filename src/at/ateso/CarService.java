package at.ateso;

public class CarService {
    private CarDao carDao;
    int mask = (1 << 3) - 1;
    private Car[] rentableCars;
    private Car[] rentedCars;

    public CarService(){
        carDao = new CarDao();
        rentableCars = carDao.getAllCars();
        rentedCars = new Car[mask + 1];
    }

    //add car
    public void addCar(Car car){
        if(car != null){
            if(!isCarAvailable(car)){
                Car[] cars = carDao.getAllCars();
                for (int i = 0; i < cars.length; i++) {
                    if(cars[i] == null){
                        cars[i] = car;
                    }
                }
            }
        }
    }

    //remove car
    public Car removeCar(Car car){
        if(car != null){
            if(isCarAvailable(car)){
                Car[] cars = carDao.getAllCars();
                for (int i = 0; i < cars.length; i++) {
                    if(cars[i].equals(car)){
                        cars[i] = null;
                    }
                }
            }
        }
        return car;
    }

    public void rentCar(Car car){
        if(car != null && isCarRentable(car)){
            for (int i = 0; i < rentableCars.length; i++) {
                if(rentableCars[i].equals(car)){
                    rentableCars[i] = car;
                }
            }
        }
    }

    //is car electric
    public boolean isElectric(Car car){
        if(car != null){
            Car[] cars = carDao.getAllCars();
            for (int i = 0; i < cars.length; i++) {
                if(cars[i].getEngine() == car.getEngine()){
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isCarAvailable(Car car){
        if(car != null){
            Car[] cars = carDao.getAllCars();
            for (int i = 0; i < cars.length; i++) {
                if(cars[i].equals(car)){
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isCarAvailable(int regNumber){
        Car[] cars = carDao.getAllCars();
        for (int i = 0; i < cars.length; i++) {
            if(cars[i].getRegNumber() == regNumber){
                return true;
            }
        }
        return false;
    }

    public boolean isCarRentable(Car car){
        if(car != null && rentableCars.length >= 1){
            for (int i = 0; i < rentableCars.length; i++) {
                if(rentableCars[i].equals(car)){
                    return true;
                }
            }
        }
        return false;
    }

}

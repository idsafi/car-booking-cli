package at.ateso.user;

import at.ateso.Engine;
import at.ateso.booking.Booking;
import at.ateso.booking.BookingService;
import at.ateso.car.Car;
import at.ateso.car.CarService;

import java.util.UUID;

public class UserService {

    private CarService carService;
    private BookingService bookingService;
    private UserDao userDao;

    public UserService(){
        this.carService = new CarService();
        this.bookingService = new BookingService();
        this.userDao = new UserDao();
        Car tiguan = new Car(202501, "VW Tiguan", Engine.DIESEL);
        Car porsche = new Car(202502, "Porsche Panamera", Engine.PETROL);
        Car tesla = new Car(202503, "Tesla", Engine.ELECTRIC);
        carService.addCar(tiguan);
        carService.addCar(porsche);
        carService.addCar(tesla);
        carService.addToRentable(tiguan);
        carService.addToRentable(tesla);
    }

    //rent a car
    public void rentCar(UUID uuid, String carName){
        //check if car is rentable
        if(carService.isCarRentable(carName)){
            //book the car
            bookingService.addBooking(uuid, carName);
        }
    }

    //return the rented car
    public void returnCar(UUID uuid, String carName){
        //check if car is rented
        if(carService.isCarRented(carName)){
            //end car booking
            bookingService.deleteBooking(uuid, carName);
        }
    }

    //show all bookings
    public Booking[] getBookings(){
        return bookingService.getBookings();
    }

    public Car[] getRentableCars(){
        return carService.getRentableCars();
    }

    public Car[] getRentedCars(){
        return carService.getRentedCars();
    }

    public User[] getUsers(){
        return userDao.getUsers();
    }

}

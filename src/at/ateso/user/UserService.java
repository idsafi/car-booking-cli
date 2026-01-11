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
    private User[] users;

    public UserService(){
        UserDao userDao = new UserDao();
        users = userDao.getUsers();
    }

    //rent a car
    public int rentCar(UUID uuid, int regNumber, CarService carService, BookingService bookingService){
        //check if car is available
        if(carService.isCarAvailable(regNumber)){
            //fetch car & user
            Car car = carService.returnCar(regNumber);
            User user = getUser(uuid);
            //book the car
            int refNumber = bookingService.addBooking(user, car, false);
            //mark car as rented
            if(refNumber >= 0){
                carService.carIsRented(regNumber);
                return refNumber;
            }
        }
        return -1;
    }

    public User getUser(UUID uuid){
        for (int i = 0; i < users.length; i++) {
            if(users[i] != null && users[i].getUid().equals(uuid)){
                return users[i];
            }
        }
        return null;
    }

    public User[] getUsers(){
        return users;
    }

}

package at.ateso;

import java.util.UUID;

public class UserService {

    UserDao userDao;
    CarService carService;
    BookingService bookingService;

    public UserService(){
        this.userDao = new UserDao();
        this.carService = new CarService();
        this.bookingService = new BookingService();
    }

    //auto mieten
    public void rentCar(UUID uuid, int regNumber, String carName){
        if(carService.isCarAvailable(regNumber)){
            bookingService.addBooking(uuid, regNumber, carName);
        }
    }
    //auto zurückgeben
}

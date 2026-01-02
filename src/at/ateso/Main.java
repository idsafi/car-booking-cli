package at.ateso;

import at.ateso.booking.BookingService;
import at.ateso.car.Car;
import at.ateso.car.CarService;
import at.ateso.user.User;
import at.ateso.user.UserDao;
import at.ateso.user.UserService;

import java.util.Arrays;
import java.util.UUID;

public class Main {
    static void main() {
        //System.out.println("1\uFE0F⃣ - Book Car\n2\uFE0F⃣ - View All User Booked Cars\n3\uFE0F⃣ - View All Bookings\n4\uFE0F⃣ - View Available Cars\n5\uFE0F⃣ - View Available Electric Cars\n6\uFE0F⃣ - View all users\n7\uFE0F⃣ - Exit");

        //user wants to rent a car
        UserService userService = new UserService();
        userService.rentCar(UUID.fromString("2ea85178-fada-4279-9d5e-eea627049fa2"), "Tesla");
        //user xy returns the car
        userService.returnCar(UUID.fromString("2ea85178-fada-4279-9d5e-eea627049fa2"), "Tesla");

    }
}

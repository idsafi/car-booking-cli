package at.ateso;

import at.ateso.booking.Booking;
import at.ateso.booking.BookingService;
import at.ateso.car.Car;
import at.ateso.car.CarService;
import at.ateso.user.User;
import at.ateso.user.UserService;
import java.util.Scanner;
import java.util.UUID;

public class Main {
    static void main() {
        System.out.println("1\uFE0F⃣ - Book Car\n2\uFE0F⃣ - View All User Booked Cars\n3\uFE0F⃣ - View All Bookings\n4\uFE0F⃣ - View Available Cars\n5\uFE0F⃣ - View Available Electric Cars\n6\uFE0F⃣ - View all users\n7\uFE0F⃣ - Exit");
        Scanner scanner = new Scanner(System.in);
        int input = 0;
        boolean flag = true;
        UserService userService = new UserService();
        CarService carService = new CarService();
        BookingService bookingService = new BookingService();
        User[] users = userService.getUsers();
        Car[] cars = carService.getRentableCars();
        Booking[] bookings = bookingService.getBookings();
        while(flag && scanner.hasNextInt()){
            input = scanner.nextInt();
            switch (input){
                case 1:
                    Scanner scanner2 = new Scanner(System.in);
                    for (Car car : cars){
                        if(car != null){
                            System.out.println(car);
                        }
                    }

                    int regNumber = 0;
                    System.out.println("➡\uFE0F select car reg number");
                    String regNumberTemp = scanner2.nextLine();
                    regNumber = Integer.parseInt(regNumberTemp);

                    for (User user : users){
                        System.out.println(user);
                    }
                    System.out.println("➡\uFE0F select user id");
                    String userID = scanner2.nextLine();

                    int refNumber = userService.rentCar(UUID.fromString(userID), regNumber, carService, bookingService);
                    if(refNumber >= 0){
                        System.out.println("\uD83C\uDF89 Successfully booked car with reg Number " + regNumber + " for user " + userID);
                        System.out.println("Booking ref: " + refNumber);
                    }
                    break;
                case 2:
                    Scanner scanner3 = new Scanner(System.in);
                    for (User user : users){
                        System.out.println(user);
                    }

                    System.out.println("➡\uFE0F select user id");
                    String userUUID = scanner3.nextLine();
                    User user = userService.getUser(UUID.fromString(userUUID));

                    if(bookingService.getTotalBookings() >= 1 && bookingService.hasUserAnyBookings(user)){
                        for (Booking booking : bookings){
                            if(booking != null && booking.getUser().equals(user)){
                                System.out.println(booking);
                            }
                        }
                    } else {
                        System.out.println("❌ user " + user + " has no cars booked.");
                    }
                    break;
                case 3:
                    if(bookingService.getTotalBookings() >= 1){
                        for (Booking booking : bookings){
                            if(booking != null){
                                System.out.println(booking);
                            }
                        }
                    } else {
                        System.out.println("No bookings available.");
                    }
                    break;
                case 4:
                    for (Car car : cars){
                        if(car != null){
                            System.out.println(car);
                        }
                    }
                    break;
                case 5:
                    for (Car car : cars){
                        if(car != null && car.isElectric()){
                            System.out.println(car);
                        }
                    }
                    break;
                case 6:
                    for (User nutzer : users){
                        System.out.println(nutzer);
                    }
                    break;
                case 7:
                    flag = false;
                    break;
                default:
                    System.out.println(input + " not a valid option!");
            }
        }
        scanner.close();
    }
}

package at.ateso.booking;

import at.ateso.car.Car;
import at.ateso.user.User;

import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

public class BookingService {
    int mask = (1 << 3) - 1;
    private Booking[] bookings = new Booking[mask + 1];
    int totalBookings = 0;

    //add booking
    public int addBooking(User user, Car car, boolean isCancelled){
        for (int i = 0; i < bookings.length; i++) {
            if(bookings[i] == null){
                bookings[i] = new Booking(user, car, isCancelled);
                totalBookings++;
                return bookings[i].getBookingId();
            }
        }
        return -1;
    }

    public boolean hasUserAnyBookings(User user){
        for (int i = 0; i < bookings.length; i++) {
            if(bookings[i] != null && bookings[i].getUser().equals(user)){
                return true;
            }
        }
        return false;
    }

    //show all bookings
    public Booking[] getBookings(){
        return bookings;
    }

    public int getTotalBookings(){
        return totalBookings;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BookingService that = (BookingService) o;
        return mask == that.mask && totalBookings == that.totalBookings && Objects.deepEquals(bookings, that.bookings);
    }

    @Override
    public int hashCode() {
        return Objects.hash(mask, Arrays.hashCode(bookings), totalBookings);
    }
}

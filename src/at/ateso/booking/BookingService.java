package at.ateso.booking;

import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

public class BookingService {
    int mask = (1 << 3) - 1;
    private Booking[] bookings = new Booking[mask + 1];
    int counter = 0;

    //add booking
    public void addBooking(UUID uuid, String carName){
        if(!carName.isEmpty()){
            for (int i = 0; i < bookings.length; i++) {
                if(bookings[i] == null){
                    bookings[i] = new Booking(uuid, carName);
                    counter++;
                    break;
                }
            }
        }
    }

    //delete booking
    public void deleteBooking(UUID uuid, String carName){
        if(!carName.isEmpty()){
            for (int i = 0; i < bookings.length; i++) {
                if(bookings[i].getUuid() == uuid){
                    bookings[i] = null;
                    counter--;
                    break;
                }
            }
        }
    }

    //show all bookings
    public Booking[] getBookings(){
        return bookings;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BookingService that = (BookingService) o;
        return mask == that.mask && counter == that.counter && Objects.deepEquals(bookings, that.bookings);
    }

    @Override
    public int hashCode() {
        return Objects.hash(mask, Arrays.hashCode(bookings), counter);
    }
}

package at.ateso;

import java.util.UUID;

public class BookingService {
    int mask = (1 << 3) - 1;
    private Booking[] bookings;

    public BookingService(){
        bookings = new Booking[mask + 1];
    }

    //add booking
    public void addBooking(UUID uuid, int regNumber, String carName){
        for (int i = 0; i < bookings.length; i++) {
            if(bookings[i] == null){
                Booking booking = new Booking(uuid, regNumber, carName);
                bookings[i] = booking;
                break;
            }
        }
    }

    //remove booking
    //storno booking
    //show all bookings
    //how many bookings
}

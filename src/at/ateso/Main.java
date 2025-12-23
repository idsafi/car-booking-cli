package at.ateso;

import java.util.UUID;

public class Main {
    static void main() {
        BookingService bookingService = new BookingService();
        bookingService.addBooking(UUID.fromString("576590ff-57a1-4df3-8430-79980eb42343"), 87393, "Porsche");
        System.out.println("1\uFE0F⃣ - Book Car");
    }
}

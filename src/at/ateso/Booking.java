package at.ateso;

import java.time.LocalDateTime;
import java.util.UUID;

public class Booking {
    private UUID uuid;
    private int regNumber;
    private String carName;
    private LocalDateTime dateTime;

    public Booking(UUID uuid, int regNumber, String carName){
        this.uuid = uuid;
        this.regNumber = regNumber;
        this.carName = carName;
        dateTime = LocalDateTime.now();
    }
}

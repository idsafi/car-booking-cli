package at.ateso.booking;

import java.time.LocalDateTime;
import java.util.UUID;

public class Booking {
    private UUID uuid;
    private String carName;
    private LocalDateTime dateTime;

    public Booking(UUID uuid, String carName){
        this.uuid = uuid;
        this.carName = carName;
        dateTime = LocalDateTime.now();
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public String getCarName() {
        return carName;
    }

    public void setCarName(String carName) {
        this.carName = carName;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }
}

package smarthome;

import java.io.Serializable;
import java.time.LocalDateTime;

public record Event(EventType type, String deviceId, String details, LocalDateTime timestamp) implements Serializable {

    public enum EventType {

        DEVICE_TURNED_ON,

        DEVICE_TURNED_OFF,

        DEVICE_ADJUSTED,

        DEVICE_ADDED,

        DEVICE_REMOVED,

        LOCK_BROKEN

    }

    @Override

    public String toString() {

        return "[" + timestamp + "] " + type + " | Устройство: " + deviceId + " | " + details;

    }

}
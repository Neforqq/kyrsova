package smarthome;

public class DoorLockFactory extends DeviceFactory {

    @Override

    public Device createDevice(String id, String name) {

        return new DoorLock(id, name);

    }

}
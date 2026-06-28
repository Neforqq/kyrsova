package smarthome;

public class LightFactory extends DeviceFactory {

    @Override

    public Device createDevice(String id, String name) {

        return new Light(id, name);

    }

}

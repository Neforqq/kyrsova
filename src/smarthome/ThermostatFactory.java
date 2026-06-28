package smarthome;

public class ThermostatFactory extends DeviceFactory {

    @Override

    public Device createDevice(String id, String name) {

        return new Thermostat(id, name);

    }

}
package smarthome;

public class Thermostat extends Device implements Adjustable {

    private int temperature;

    public Thermostat(String id, String name) {

        super(id, name);

        this.temperature = 22;

    }

    @Override

    public void adjust(int value) {

        this.temperature = Math.max(15, Math.min(30, value));

        System.out.println("Температура " + name + " установлена на " + temperature + "°C");

    }

    @Override

    public int getCurrentValue() { return temperature; }

    @Override

    public String getStatus() {

        return String.format("Термостат '%s' [%s] | Температура: %d°C", name, (isOn ? "Вкл" : "Выкл"), temperature);

    }

    @Override

    public DeviceMemento saveStateToMemento() {

        return new DeviceMemento(this.isOn, this.temperature);

    }

    @Override

    public void restoreStateFromMemento(DeviceMemento memento) {

        this.isOn = memento.isStateOn();

        this.temperature = memento.getAdditionalParam();

    }

}
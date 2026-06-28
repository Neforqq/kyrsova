package smarthome;

public class Light extends Device implements Adjustable {

    private int brightness;

    public Light(String id, String name) {

        super(id, name);

        this.brightness = 100;

    }

    @Override

    public void adjust(int value) {

        this.brightness = Math.max(0, Math.min(100, value));

        System.out.println("Яркость " + name + " установлена на " + brightness + "%");

    }

    @Override

    public int getCurrentValue() { return brightness; }

    @Override

    public String getStatus() {

        return String.format("Лампа '%s' [%s] | Яркость: %d%%", name, (isOn ? "Вкл" : "Выкл"), brightness);

    }

    @Override

    public DeviceMemento saveStateToMemento() {

        return new DeviceMemento(this.isOn, this.brightness);

    }

    @Override

    public void restoreStateFromMemento(DeviceMemento memento) {

        this.isOn = memento.isStateOn();

        this.brightness = memento.getAdditionalParam();

    }

}

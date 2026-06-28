package smarthome;

public class DoorLock extends Device {

    private boolean locked;

    private boolean broken;

    public DoorLock(String id, String name) {

        super(id, name);

        this.locked = true;

        this.broken = false;

    }

    public void lock() {

        if (broken) {

            System.out.println("Замок " + name + " сломан! Нельзя запереть.");

            return;

        }

        locked = true;

        isOn = true;

        System.out.println("Замок " + name + " заперт.");

    }

    public void unlock() {

        if (broken) {

            System.out.println("Замок " + name + " сломан! Нельзя отпереть.");

            return;

        }

        locked = false;

        isOn = true;

        System.out.println("Замок " + name + " отперт.");

    }

    public void breakLock() {

        broken = true;

        locked = false;

        isOn = false;

        System.out.println("!!! Замок " + name + " ВЗЛОМАН !!!");

    }

    public boolean isLocked() { return locked; }

    public boolean isBroken() { return broken; }

    @Override

    public void turnOn() { lock(); }

    @Override

    public void turnOff() { unlock(); }

    @Override

    public String getStatus() {

        String state = broken ? "Взломан" : (locked ? "Заперт" : "Отперт");

        return String.format("Замок '%s' [%s]", name, state);

    }

    @Override

    public DeviceMemento saveStateToMemento() {

        int param = 0;

        if (broken) param = -1;

        else if (locked) param = 1;

        return new DeviceMemento(this.isOn, param);

    }

    @Override

    public void restoreStateFromMemento(DeviceMemento memento) {

        int param = memento.getAdditionalParam();

        this.isOn = memento.isStateOn();

        if (param == -1) { broken = true; locked = false; }

        else if (param == 1) { broken = false; locked = true; }

        else { broken = false; locked = false; }

    }

}
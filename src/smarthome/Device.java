package smarthome;

import java.io.Serializable;

public abstract class Device implements Controllable, Serializable {

    protected String id;

    protected String name;

    protected boolean isOn;

    public Device(String id, String name) {

        this.id = id;

        this.name = name;

        this.isOn = false;

    }

    public String getId() { return id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    @Override

    public void turnOn() {

        isOn = true;

        System.out.println(name + " включено.");

    }

    @Override

    public void turnOff() {

        isOn = false;

        System.out.println(name + " выключено.");

    }

    @Override

    public boolean isOn() {

        return isOn;

    }

    public abstract String getStatus();

    public abstract DeviceMemento saveStateToMemento();

    public abstract void restoreStateFromMemento(DeviceMemento memento);

    public static class DeviceMemento implements Serializable {

        private final boolean stateOn;

        private final int additionalParam;

        public DeviceMemento(boolean stateOn, int additionalParam) {

            this.stateOn = stateOn;

            this.additionalParam = additionalParam;

        }

        public boolean isStateOn() { return stateOn; }

        public int getAdditionalParam() { return additionalParam; }

    }

}
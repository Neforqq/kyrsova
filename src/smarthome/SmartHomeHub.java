package smarthome;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class SmartHomeHub {
    private static volatile SmartHomeHub instance;

    private final Map<String, Device> devices = new ConcurrentHashMap<>();
    private final Map<String, User> users = new ConcurrentHashMap<>();
    private final Map<String, Stack<Device.DeviceMemento>> history = new HashMap<>();

    private final List<EventListener> listeners = new ArrayList<>();

    private SmartHomeHub() {
        users.put("admin", new Administrator("admin", "Главный администратор", "admin123"));
    }

    public static SmartHomeHub getInstance() {
        if (instance == null) {
            synchronized (SmartHomeHub.class) {
                if (instance == null) instance = new SmartHomeHub();
            }
        }
        return instance;
    }

    public void subscribe(EventListener listener) { listeners.add(listener); }
    public void unsubscribe(EventListener listener) { listeners.remove(listener); }
    private void notifyAllListeners(Event event) {
        listeners.forEach(l -> l.onEvent(event));
    }

    public void addUser(User user) { users.put(user.getId(), user); }
    public User getUser(String id) { return users.get(id); }
    public void listUsers() {
        System.out.println("\n--- ПОЛЬЗОВАТЕЛИ ---");
        users.values().forEach(u -> System.out.println(u.getId() + " (" + u.getRole() + "): " + u.getName()));
    }

    public void addDevice(Device device) {
        devices.put(device.getId(), device);
        history.put(device.getId(), new Stack<>());
        notifyAllListeners(new Event(Event.EventType.DEVICE_ADDED, device.getId(),
                "Устройство '" + device.getName() + "' добавлено", LocalDateTime.now()));
    }

    public void removeDevice(String deviceId) throws DeviceNotFoundException {
        Device d = devices.remove(deviceId);
        if (d == null) throw new DeviceNotFoundException("Устройство " + deviceId + " не найдено.");
        history.remove(deviceId);
        notifyAllListeners(new Event(Event.EventType.DEVICE_REMOVED, deviceId,
                "Устройство '" + d.getName() + "' удалено", LocalDateTime.now()));
    }

    public Device getDevice(String deviceId) throws DeviceNotFoundException {
        Device d = devices.get(deviceId);
        if (d == null) throw new DeviceNotFoundException("Устройство " + deviceId + " не найдено.");
        return d;
    }

    public List<Device> getAllDevices() {
        return new ArrayList<>(devices.values());
    }

    public void listDevices() {
        System.out.println("\n--- УСТРОЙСТВА ---");
        if (devices.isEmpty()) {
            System.out.println("Нет устройств.");
        } else {
            devices.values().forEach(d -> System.out.println(d.getId() + " : " + d.getStatus()));
        }
    }

    public void turnOnDevice(String deviceId) throws DeviceNotFoundException {
        Device d = getDevice(deviceId);
        d.turnOn();
        notifyAllListeners(new Event(Event.EventType.DEVICE_TURNED_ON, deviceId, "", LocalDateTime.now()));
    }

    public void turnOffDevice(String deviceId) throws DeviceNotFoundException {
        Device d = getDevice(deviceId);
        d.turnOff();
        notifyAllListeners(new Event(Event.EventType.DEVICE_TURNED_OFF, deviceId, "", LocalDateTime.now()));
    }

    public void adjustDevice(String deviceId, int value) throws DeviceNotFoundException {
        Device d = getDevice(deviceId);
        if (d instanceof Adjustable adj) {
            adj.adjust(value);
            notifyAllListeners(new Event(Event.EventType.DEVICE_ADJUSTED, deviceId,
                    "Значение: " + adj.getCurrentValue(), LocalDateTime.now()));
        } else {
            System.out.println("Устройство " + deviceId + " не поддерживает регулировку.");
        }
    }

    public void breakLock(String deviceId) throws DeviceNotFoundException {
        Device d = getDevice(deviceId);
        if (d instanceof DoorLock lock) {
            lock.breakLock();
            notifyAllListeners(new Event(Event.EventType.LOCK_BROKEN, deviceId, "Замок взломан!", LocalDateTime.now()));
        } else {
            System.out.println("Устройство " + deviceId + " не является замком.");
        }
    }

    public void saveDeviceState(String deviceId) throws DeviceNotFoundException {
        Device d = getDevice(deviceId);
        Stack<Device.DeviceMemento> stack = history.get(deviceId);
        stack.push(d.saveStateToMemento());
        System.out.println("Состояние устройства " + deviceId + " сохранено.");
    }

    public void restoreDeviceState(String deviceId) throws DeviceNotFoundException {
        Device d = getDevice(deviceId);
        Stack<Device.DeviceMemento> stack = history.get(deviceId);
        if (stack.isEmpty()) {
            System.out.println("История состояний устройства " + deviceId + " пуста.");
            return;
        }
        d.restoreStateFromMemento(stack.pop());
        System.out.println("Состояние устройства " + deviceId + " восстановлено.");
    }
}
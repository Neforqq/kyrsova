package smarthome;

import java.util.Scanner;

public class  Main {
    public static void main(String[] args) {
        SmartHomeHub hub = SmartHomeHub.getInstance();

        StatisticsCollector stats = new StatisticsCollector();
        hub.subscribe(stats);

        Scanner scanner = new Scanner(System.in);

        User currentUser = null;
        System.out.println("=== ВХОД В СИСТЕМУ ===");
        System.out.println("(подсказка: admin / admin123)");

        while (currentUser == null) {
            System.out.print("Логин: ");
            String login = scanner.nextLine().trim();
            System.out.print("Пароль: ");
            String pwd = scanner.nextLine().trim();

            User u = hub.getUser(login);
            if (u == null) {
                System.out.println("Пользователь с логином '" + login + "' не найден.");
            } else if (!u.checkPassword(pwd)) {
                System.out.println("Неверный пароль для пользователя '" + login + "'.");
            } else {
                currentUser = u;
                System.out.println("Добро пожаловать, " + u.getName() + " (" + u.getRole() + ")!");
            }
        }

        boolean isAdmin = currentUser instanceof Administrator;

        System.out.println("\n=== СИСТЕМА 'РОЗУМНИЙ ДIМ' ===");

        while (true) {
            System.out.println("\n--- МЕНЮ ---");
            System.out.println("1. Список устройств");
            System.out.println("2. Включить устройство");
            System.out.println("3. Выключить устройство");
            System.out.println("4. Регулировать устройство");
            if (isAdmin) {
                System.out.println("5. Добавить устройство");
                System.out.println("6. Удалить устройство");
                System.out.println("7. Взломать замок");
                System.out.println("8. Список пользователей");
                System.out.println("9. Добавить пользователя");
            }
            System.out.println("10. Сохранить состояние устройства");
            System.out.println("11. Восстановить состояние устройства");
            System.out.println("12. Статистика");
            System.out.println("13. Полный журнал событий");
            System.out.println("0. Выход");
            System.out.print("> ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Неверный ввод.");
                continue;
            }

            try {
                switch (choice) {
                    case 1 -> hub.listDevices();
                    case 2 -> {
                        System.out.print("ID устройства: ");
                        hub.turnOnDevice(scanner.nextLine());
                    }
                    case 3 -> {
                        System.out.print("ID устройства: ");
                        hub.turnOffDevice(scanner.nextLine());
                    }
                    case 4 -> {
                        System.out.print("ID устройства: ");
                        String id = scanner.nextLine();
                        System.out.print("Новое значение: ");
                        int val = Integer.parseInt(scanner.nextLine());
                        hub.adjustDevice(id, val);
                    }
                    case 5 -> {
                        if (!isAdmin) break;
                        System.out.print("Тип (light/thermostat/lock): ");
                        String type = scanner.nextLine();
                        System.out.print("ID: ");
                        String id = scanner.nextLine();
                        System.out.print("Название: ");
                        String name = scanner.nextLine();
                        DeviceFactory factory = switch (type) {
                            case "light" -> new LightFactory();
                            case "thermostat" -> new ThermostatFactory();
                            case "lock" -> new DoorLockFactory();
                            default -> null;
                        };
                        if (factory != null) {
                            hub.addDevice(factory.createDevice(id, name));
                        } else {
                            System.out.println("Неизвестный тип устройства.");
                        }
                    }
                    case 6 -> {
                        if (!isAdmin) break;
                        System.out.print("ID устройства: ");
                        hub.removeDevice(scanner.nextLine());
                    }
                    case 7 -> {
                        if (!isAdmin) break;
                        System.out.print("ID замка: ");
                        hub.breakLock(scanner.nextLine());
                    }
                    case 8 -> { if (isAdmin) hub.listUsers(); }
                    case 9 -> {
                        if (!isAdmin) break;
                        System.out.print("Логин: ");
                        String lid = scanner.nextLine();
                        System.out.print("Имя: ");
                        String lname = scanner.nextLine();
                        System.out.print("Пароль: ");
                        String lpwd = scanner.nextLine();
                        System.out.print("Роль (admin/resident): ");
                        String role = scanner.nextLine();
                        if (role.equalsIgnoreCase("admin")) {
                            hub.addUser(new Administrator(lid, lname, lpwd));
                        } else {
                            hub.addUser(new Resident(lid, lname, lpwd));
                        }
                        System.out.println("Пользователь добавлен.");
                    }
                    case 10 -> {
                        System.out.print("ID устройства: ");
                        hub.saveDeviceState(scanner.nextLine());
                    }
                    case 11 -> {
                        System.out.print("ID устройства: ");
                        hub.restoreDeviceState(scanner.nextLine());
                    }
                    case 12 -> stats.printStatistics();
                    case 13 -> stats.printFullLog();
                    case 0 -> {
                        System.out.println("Завершение работы...");
                        return;
                    }
                    default -> System.out.println("Неверная команда.");
                }
            } catch (DeviceNotFoundException e) {
                System.out.println("Ошибка: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
}
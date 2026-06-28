package smarthome;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class StatisticsCollector implements EventListener {

    private final Map<Event.EventType, AtomicInteger> counter = new HashMap<>();

    private final List<Event> eventLog = new ArrayList<>();

    public StatisticsCollector() {

        for (Event.EventType type : Event.EventType.values()) {

            counter.put(type, new AtomicInteger(0));

        }

    }

    @Override

    public void onEvent(Event event) {

        counter.get(event.type()).incrementAndGet();

        eventLog.add(event);

        System.out.println("[LOG] " + event);

    }

    public void printStatistics() {

        System.out.println("\n=== СТАТИСТИКА СОБЫТИЙ ===");

        counter.forEach((type, count) -> System.out.printf("%-25s: %d%n", type, count.get()));

    }

    public void printFullLog() {

        System.out.println("\n=== ПОЛНЫЙ ЖУРНАЛ СОБЫТИЙ ===");

        eventLog.forEach(System.out::println);

    }

}
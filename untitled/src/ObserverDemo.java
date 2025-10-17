package patterns.observer;

import java.util.*;

interface IObserver {
    void update(float temperature);
}

interface ISubject {
    void registerObserver(IObserver observer);
    void removeObserver(IObserver observer);
    void notifyObservers();
}

class WeatherStation implements ISubject {
    private final List<IObserver> observers = new ArrayList<>();
    private float temperature;

    public void registerObserver(IObserver observer) {
        if (observer != null && !observers.contains(observer)) observers.add(observer);
    }

    public void removeObserver(IObserver observer) {
        if (!observers.remove(observer)) {
            System.out.println("========================");
            System.out.println("попытка удалить несуществующего наблюдателя");
        }
    }

    public void notifyObservers() {
        for (IObserver o : new ArrayList<>(observers)) o.update(temperature);
    }

    public void setTemperature(float newTemperature) {
        if (Float.isNaN(newTemperature)) {
            System.out.println("========================");
            System.out.println("некорректные данные о температуре");
            return;
        }
        System.out.println("========================");
        System.out.println("изменение температуры: " + newTemperature + "°C");
        temperature = newTemperature;
        notifyObservers();
    }
}

class WeatherDisplay implements IObserver {
    private final String name;

    public WeatherDisplay(String name) {
        this.name = name;
    }

    public void update(float temperature) {
        System.out.println(name + " показывает новую температуру: " + temperature + "°C");
    }
}

class EmailAlert implements IObserver {
    private final String email;

    public EmailAlert(String email) {
        this.email = email;
    }

    public void update(float temperature) {
        System.out.println("email-оповещение на " + email + ": температура " + temperature + "°C");
    }
}

class SoundAlarm implements IObserver {
    private final String location;

    public SoundAlarm(String location) {
        this.location = location;
    }

    public void update(float temperature) {
        System.out.println("звуковое оповещение (" + location + "): " + temperature + "°C");
    }
}

public class ObserverDemo {
    public static void main(String[] args) {
        WeatherStation station = new WeatherStation();

        IObserver mobile = new WeatherDisplay("мобильное приложение");
        IObserver billboard = new WeatherDisplay("электронное табло");
        IObserver email = new EmailAlert("alerts@site.com");
        IObserver alarm = new SoundAlarm("входной холл");

        station.registerObserver(mobile);
        station.registerObserver(billboard);
        station.registerObserver(email);
        station.registerObserver(alarm);

        station.setTemperature(25.0f);
        station.setTemperature(30.5f);

        station.removeObserver(email);
        station.setTemperature(28.0f);

        station.removeObserver(new WeatherDisplay("неизвестный"));
        station.setTemperature(Float.NaN);
    }
}
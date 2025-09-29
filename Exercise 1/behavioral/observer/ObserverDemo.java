package behavioral.observer;

public class ObserverDemo {
    public static void main(String[] args) {
        WeatherStation station = new WeatherStation();

        MobileDisplay user1 = new MobileDisplay("Alice");
        MobileDisplay user2 = new MobileDisplay("Bob");

        station.addObserver(user1);
        station.addObserver(user2);

        station.setWeather("Rainy");
        station.setWeather("Sunny");
    }
}

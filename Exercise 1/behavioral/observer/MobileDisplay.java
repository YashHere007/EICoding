package behavioral.observer;

public class MobileDisplay implements Observer {
    private String userName;

    public MobileDisplay(String userName) {
        this.userName = userName;
    }

    @Override
    public void update(String weather) {
        System.out.println(userName + " received update: Weather changed to " + weather);
    }
}

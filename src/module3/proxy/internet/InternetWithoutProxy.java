package module3.proxy.internet;

public class InternetWithoutProxy implements Internet {
    @Override
    public void connectToInternet(String url) {
        System.out.println("Подключение к " + url);
    }
}
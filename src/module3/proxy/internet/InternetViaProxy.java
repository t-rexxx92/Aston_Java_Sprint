package module3.proxy.internet;
import java.util.ArrayList;
import java.util.List;

public class InternetViaProxy implements  Internet {

    private InternetWithoutProxy internetNoneProxy = new InternetWithoutProxy();
    private static List<String> bannedSites;
    static {
        bannedSites = new ArrayList<>();
        bannedSites.add("https://www.facebook.com");
        bannedSites.add("https://www.youtube.com");
        bannedSites.add("https://www.instagram.com");
    }

    @Override
    public void connectToInternet(String url) {
        System.out.println("Проверка доступа к ресурсу...");
        if (bannedSites.contains(url)) {
            System.out.println("Доступ к " + url + " заблокирован.");
            return;
        }
        internetNoneProxy.connectToInternet(url);
    }
}

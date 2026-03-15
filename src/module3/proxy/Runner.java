package module3.proxy;

import module3.proxy.internet.Internet;
import module3.proxy.internet.InternetViaProxy;

public class Runner {
    public static void main(String[] args) {
        Internet internet = new InternetViaProxy();

        internet.connectToInternet("http://www.google.com");
        internet.connectToInternet("http://www.vk.com");

        internet.connectToInternet("https://www.instagram.com");
        internet.connectToInternet("https://www.youtube.com");
    }
}

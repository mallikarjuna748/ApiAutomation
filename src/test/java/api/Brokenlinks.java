package api;

import static org.hamcrest.Matchers.empty;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Brokenlinks {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get(
                "https://www.selenium.dev/selenium/web/locators_tests/locators.html");

        List<WebElement> links = driver.findElements(By.tagName("a"));
        for (WebElement link : links) {
            String url = link.getAttribute("href");

            if (url == null || url.isEmpty()) {
                continue;
            }
            try {
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();
                HttpResponse<Void> response = client.send(request, HttpResponse.BodyHandlers.discarding());
                int statusCode = response.statusCode();
                if (statusCode >= 400) {
                    System.out.println("Broken link:" + url + " status code: " + statusCode);
                } else {
                    System.out.println("Not Broken:" + url + " Status code: " + statusCode);
                }
            } catch (Exception e) {
                System.out.println("Un Handled:" + url);
            }
        }
        driver.quit();
    }
}

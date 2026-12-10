package api;
import java.util.HashSet;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class MainFun{
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.com/");

        String parentWindow = driver.getWindowHandle();

        System.out.println("Parent Window:"+driver.getTitle());


        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.facebook.com/");
        System.out.println("New window:"+driver.getTitle());

        Set<String>windows = driver.getWindowHandles();

        for(String window:windows){
            System.out.println("Window Handles: "+window);
        }
        driver.close();
        driver.switchTo().window(parentWindow);
        System.out.println("Check parent window :"+driver.getTitle());
        driver.quit();
        
    }
}

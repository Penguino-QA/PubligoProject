package tests;

import config.PropertiesReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class TestBase {

    //dostepny parametr chrome lub edge
    //czytanie parametrow z pliku konfiguracyjnego
    private static final String browser = PropertiesReader.read("browser");
    private static final String url = PropertiesReader.read("url");
    // Tworzenie instancji przegladarki internetowej
    public WebDriver driver;

    @BeforeMethod
    public void setUp() {
        //Ustawienia przegladarki
        ChromeOptions options = new ChromeOptions();
        EdgeOptions edgeOptions = new EdgeOptions();

        //Maksymalizacja okna przegladarki - pelny ekran
        options.addArguments("--start-maximized");
        edgeOptions.addArguments("--start-maximized");

        // dodanie opcji wylaczenia wyszukiwarki w przegladarce
        options.addArguments("--disable-search-engine-choice-screen");
        edgeOptions.addArguments("--disable-search-engine-choice-screen");

        //ustawienie trybu prywatnosci w przegladarce (incognito)
        //options.addArguments("--incognito");
        //edgeOptions.addArguments("--incognito");

        //ustawienie opcji wylaczenia informacji cache
        options.addArguments("--disable-application-cache");
        edgeOptions.addArguments("--disable-application-cache");

        /*********** Mechanizm wyboru przegladarki*************/
        // jesli parametr rowna sie chrome to uruchomimy chrome
        // jesli parametr rowna sie edge to uruchomimy edge
        if(browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver(options);
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver(edgeOptions);
        }

        driver.get(url);
    }

    @AfterMethod
    public void cleanUp() {
        driver.quit();
    }



}

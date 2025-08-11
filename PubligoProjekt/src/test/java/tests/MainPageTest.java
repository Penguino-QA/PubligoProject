package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.MainPage;

public class MainPageTest extends TestBase {

    /**************Sekcja techniczna**************/
    //inicyalizacja strony Ankiety
    private MainPage mainPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        //Inicjalizacja Ankieta Page
        mainPage = new MainPage(driver);
    }

    /*********************Sekcja testow****************/

    @Test(priority = 10, enabled = true, description = "Test poprawności URL strony głównej")
    public void weryfikacjaUrlStronyGlownej() {
        Assert.assertEquals(driver.getCurrentUrl(), "http://www.selenium-shop.pl/",
                "URL głównej strony nie zgadza się");
    }

    @Test(priority = 20, enabled = true, description = "Test poprawności tytułu strony głównej")
    public void weryfikacjaTytuluStronyGlownej() {
        Assert.assertEquals(driver.getTitle(), "Selenium Shop Automatyzacja Testów",
                "Tytuł strony głównej nie zgadza się");
    }


}

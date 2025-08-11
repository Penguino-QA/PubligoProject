package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PubligoAnkietyPage;
import pages.PubligoTagiPage;


public class PubligoAnkietyPageTest extends TestBase {

    /**************Sekcja techniczna**************/
    //inicyalizacja strony Ankiety
    private PubligoAnkietyPage publigoAnkietyPage;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        //Inicjalizacja Ankieta Page
        publigoAnkietyPage = new PubligoAnkietyPage(driver);
        loginPage = new LoginPage(driver);
    }

    /*********************Sekcja testow****************/

    @Test(priority = 10, enabled = true, description = "")
    public void checkUrlAnkietyPage() {
        loginPage.logIn();
        publigoAnkietyPage.goToAnkietyPage();
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://mmrmqpr585.publigo.onl/wp-admin/admin.php?page=publigo-surveys",
                "Url is incorrect");
    }

    @Test(priority = 10, enabled = true, description = "")
    public void checkTitleTagiPage() {
        loginPage.logIn();
        publigoAnkietyPage.goToAnkietyPage();
        Assert.assertEquals(driver.getTitle(), "Wypełnione ankiety ‹ Platforma kursów online 2 — WordPress",
                "Title is incorrect");
    }



}

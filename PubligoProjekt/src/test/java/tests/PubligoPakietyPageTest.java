package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PubligoPakietyPage;
import pages.PubligoPanelPage;


public class PubligoPakietyPageTest extends TestBase {

    /**************Sekcja techniczna**************/
    //inicyalizacja strony Ankiety
    private PubligoPakietyPage publigoPakietyPage;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        //Inicjalizacja Ankieta Page
        publigoPakietyPage = new PubligoPakietyPage(driver);
        loginPage = new LoginPage(driver);
    }

    /*********************Sekcja testow****************/

    @Test(priority = 10, enabled = true, description = "")
    public void checkUrlPakietyPage() {
        loginPage.logIn();
        publigoPakietyPage.goToPakietyPage();
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://mmrmqpr585.publigo.onl/wp-admin/admin.php?page=publigo-packages",
                "Url is incorrect");
    }

    @Test(priority = 10, enabled = true, description = "")
    public void checkTitlePakietyPage() {
        loginPage.logIn();
        publigoPakietyPage.goToPakietyPage();
        Assert.assertEquals(driver.getTitle(), "Pakiety ‹ Platforma kursów online 2 — WordPress",
                "Title is incorrect");
    }



}

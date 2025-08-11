package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.PubligoPanelPage;


public class PubligoPanelPageTest extends TestBase {

    /**************Sekcja techniczna**************/
    //inicyalizacja strony Ankiety
    private PubligoPanelPage publigoPanelPage;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        //Inicjalizacja Ankieta Page
        publigoPanelPage = new PubligoPanelPage(driver);
        loginPage = new LoginPage(driver);
    }

    /*********************Sekcja testow****************/

    @Test(priority = 10, enabled = true, description = "")
    public void checkUrlPanelPage() {
        loginPage.logIn();
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://mmrmqpr585.publigo.onl/wp-admin/admin.php?page=wpidea-dashboard",
                "Url is incorrect");
    }

    @Test(priority = 10, enabled = true, description = "")
    public void checkTitlePanelPage() {
        loginPage.logIn();
        Assert.assertEquals(driver.getTitle(), "Kokpit ‹ Platforma kursów online 2 — WordPress",
                "Title is incorrect");
    }



}

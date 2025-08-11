package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PubligoMediaPage;
import pages.PubligoPomocPage;


public class PubligoMediaPageTest extends TestBase {

    /**************Sekcja techniczna**************/
    //inicyalizacja strony Ankiety
    private PubligoMediaPage publigoMediaPage;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        //Inicjalizacja Ankieta Page
        publigoMediaPage = new PubligoMediaPage(driver);
        loginPage = new LoginPage(driver);
    }

    /*********************Sekcja testow****************/

    @Test(priority = 10, enabled = true, description = "")
    public void checkUrlMediaPage() {
        loginPage.logIn();
        publigoMediaPage.goToMediaPage();
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://mmrmqpr585.publigo.onl/wp-admin/admin.php?page=wp-idea-videos",
                "Url is incorrect");
    }

    @Test(priority = 10, enabled = true, description = "")
    public void checkTitleMediaPage() {
        loginPage.logIn();
        publigoMediaPage.goToMediaPage();
        Assert.assertEquals(driver.getTitle(), "Wideo ‹ Platforma kursów online 2 — WordPress",
                "Title is incorrect");
    }



}

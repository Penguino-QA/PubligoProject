package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PubligoMediaPage;
import pages.PubligoStronyPage;


public class PubligoStronyPageTest extends TestBase {

    /**************Sekcja techniczna**************/
    //inicyalizacja strony Ankiety
    private PubligoStronyPage publigoStronyPage;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        //Inicjalizacja Ankieta Page
        publigoStronyPage = new PubligoStronyPage(driver);
        loginPage = new LoginPage(driver);
    }

    /*********************Sekcja testow****************/

    @Test(priority = 10, enabled = true, description = "")
    public void checkUrlStronyPage() {
        loginPage.logIn();
        publigoStronyPage.goToStronyPage();
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://mmrmqpr585.publigo.onl/wp-admin/edit.php?post_type=page",
                "Url is incorrect");
    }

    @Test(priority = 10, enabled = true, description = "")
    public void checkTitleStronyPage() {
        loginPage.logIn();
        publigoStronyPage.goToStronyPage();
        Assert.assertEquals(driver.getTitle(), "Strony ‹ Platforma kursów online 2 — WordPress",
                "Title is incorrect");
    }



}

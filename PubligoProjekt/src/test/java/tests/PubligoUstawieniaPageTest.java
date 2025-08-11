package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PubligoUstawieniaPage;
import pages.PubligoUzytkownicyPage;


public class PubligoUstawieniaPageTest extends TestBase {

    /**************Sekcja techniczna**************/
    //inicyalizacja strony Ankiety
    private PubligoUstawieniaPage publigoUstawieniaPage;
    private LoginPage loginPage;


    @BeforeMethod
    public void setUp() {
        super.setUp();
        //Inicjalizacja Ankieta Page
        publigoUstawieniaPage = new PubligoUstawieniaPage(driver);
        loginPage = new LoginPage(driver);
    }

    /*********************Sekcja testow****************/

    @Test(priority = 10, enabled = true, description = "")
    public void checkUrlUstawieniaPage() {
        loginPage.logIn();
        publigoUstawieniaPage.goToUstawieniaPage();
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://mmrmqpr585.publigo.onl/wp-admin/admin.php?page=wp-idea-settings&autofocus=general",
                "Url is incorrect");
    }

    @Test(priority = 10, enabled = true, description = "")
    public void checkTitleUstawieniaPage() {
        loginPage.logIn();
        publigoUstawieniaPage.goToUstawieniaPage();
        Assert.assertEquals(driver.getTitle(), "Ustawienia ‹ Platforma kursów online 2 — WordPress",
                "Title is incorrect");
    }



}

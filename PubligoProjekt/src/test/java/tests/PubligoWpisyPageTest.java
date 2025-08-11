package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PubligoStronyPage;
import pages.PubligoWpisyPage;


public class PubligoWpisyPageTest extends TestBase {

    /**************Sekcja techniczna**************/
    //inicyalizacja strony Ankiety
    private PubligoWpisyPage publigoWpisyPage;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        //Inicjalizacja Ankieta Page
        publigoWpisyPage = new PubligoWpisyPage(driver);
        loginPage = new LoginPage(driver);
    }

    /*********************Sekcja testow****************/

    @Test(priority = 10, enabled = true, description = "")
    public void checkUrlWpisyPage() {
        loginPage.logIn();
        publigoWpisyPage.goToWpisyPage();
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://mmrmqpr585.publigo.onl/wp-admin/edit.php",
                "Url is incorrect");
    }

    @Test(priority = 10, enabled = true, description = "")
    public void checkTitleWpisyPage() {
        loginPage.logIn();
        publigoWpisyPage.goToWpisyPage();
        Assert.assertEquals(driver.getTitle(), "Wpisy ‹ Platforma kursów online 2 — WordPress",
                "Title is incorrect");
    }



}

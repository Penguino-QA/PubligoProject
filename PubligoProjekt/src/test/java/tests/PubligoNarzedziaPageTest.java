package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PubligoNarzedziaPage;
import pages.PubligoUstawieniaPage;


public class PubligoNarzedziaPageTest extends TestBase {

    /**************Sekcja techniczna**************/
    //inicyalizacja strony Ankiety
    private PubligoNarzedziaPage publigoNarzedziaPage;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        //Inicjalizacja Ankieta Page
        publigoNarzedziaPage = new PubligoNarzedziaPage(driver);
        loginPage = new LoginPage(driver);
    }

    /*********************Sekcja testow****************/

    @Test(priority = 10, enabled = true, description = "")
    public void checkUrlNarzedziaPage() {
        loginPage.logIn();
        publigoNarzedziaPage.goToNarzedziaPage();
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://mmrmqpr585.publigo.onl/wp-admin/admin.php?page=wp-idea-tools",
                "Url is incorrect");
    }

    @Test(priority = 10, enabled = true, description = "")
    public void checkTitleNarzedziaPage() {
        loginPage.logIn();
        publigoNarzedziaPage.goToNarzedziaPage();
        Assert.assertEquals(driver.getTitle(), "Narzędzia ‹ Platforma kursów online 2 — WordPress",
                "Title is incorrect");
    }



}

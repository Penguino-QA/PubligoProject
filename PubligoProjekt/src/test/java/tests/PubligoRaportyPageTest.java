package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PubligoRaportyPage;
import pages.PubligoZwiekszSprzedazPage;


public class PubligoRaportyPageTest extends TestBase {

    /**************Sekcja techniczna**************/
    //inicyalizacja strony Ankiety
    private PubligoRaportyPage publigoRaportyPage;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        //Inicjalizacja Ankieta Page
        publigoRaportyPage = new PubligoRaportyPage(driver);
        loginPage = new LoginPage(driver);
    }

    /*********************Sekcja testow****************/

    @Test(priority = 10, enabled = true, description = "")
    public void checkUrlRaportyPage() {
        loginPage.logIn();
        publigoRaportyPage.goToRaportyPage();
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://mmrmqpr585.publigo.onl/wp-admin/admin.php?page=publigo-sales-report",
                "Url is incorrect");
    }

    @Test(priority = 10, enabled = true, description = "")
    public void checkTitleRaportyPage() {
        loginPage.logIn();
        publigoRaportyPage.goToRaportyPage();
        Assert.assertEquals(driver.getTitle(), "Raporty ‹ Platforma kursów online 2 — WordPress",
                "Title is incorrect");
    }



}

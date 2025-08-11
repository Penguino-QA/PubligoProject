package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PubligoSprzedazPage;
import pages.PubligoZwiekszSprzedazPage;


public class PubligoZwiekszSprzedazPageTest extends TestBase {

    /**************Sekcja techniczna**************/
    //inicyalizacja strony Ankiety
    private PubligoZwiekszSprzedazPage publigoZwiekszSprzedazPage;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        //Inicjalizacja Ankieta Page
        publigoZwiekszSprzedazPage = new PubligoZwiekszSprzedazPage(driver);
        loginPage = new LoginPage(driver);
    }

    /*********************Sekcja testow****************/

    @Test(priority = 10, enabled = true, description = "")
    public void checkUrlZwiekszSprzedazPage() {
        loginPage.logIn();
        publigoZwiekszSprzedazPage.goToZwiekszSprzedazPage();
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://mmrmqpr585.publigo.onl/wp-admin/admin.php?page=publigo-increasing-sales",
                "Url is incorrect");
    }

    @Test(priority = 10, enabled = true, description = "")
    public void checkTitleZwiekszSprzedazPage() {
        loginPage.logIn();
        publigoZwiekszSprzedazPage.goToZwiekszSprzedazPage();
        Assert.assertEquals(driver.getTitle(), "Zwiększ sprzedaż ‹ Platforma kursów online 2 — WordPress",
                "Title is incorrect");
    }



}

package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PubligoKategoriePage;
import pages.PubligoPakietyPage;


public class PubligoKategoriePageTest extends TestBase {

    /**************Sekcja techniczna**************/
    //inicyalizacja strony Ankiety
    private PubligoKategoriePage publigoKategoriePage;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        //Inicjalizacja Ankieta Page
        publigoKategoriePage = new PubligoKategoriePage(driver);
        loginPage = new LoginPage(driver);
    }

    /*********************Sekcja testow****************/

    @Test(priority = 10, enabled = true, description = "")
    public void checkUrlKategoriePage() {
        loginPage.logIn();
        publigoKategoriePage.goToKategoriePage();
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://mmrmqpr585.publigo.onl/wp-admin/edit-tags.php?taxonomy=download_category&post_type=download",
                "Url is incorrect");
    }

    @Test(priority = 10, enabled = true, description = "")
    public void checkTitleKategoriePage() {
        loginPage.logIn();
        publigoKategoriePage.goToKategoriePage();
        Assert.assertEquals(driver.getTitle(), "Kategorie ‹ Platforma kursów online 2 — WordPress",
                "Title is incorrect");
    }



}

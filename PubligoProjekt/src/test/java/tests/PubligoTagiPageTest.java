package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PubligoKategoriePage;
import pages.PubligoTagiPage;


public class PubligoTagiPageTest extends TestBase {

    /**************Sekcja techniczna**************/
    //inicyalizacja strony Ankiety
    private PubligoTagiPage publigoTagiPage;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        //Inicjalizacja Ankieta Page
        publigoTagiPage = new PubligoTagiPage(driver);
        loginPage = new LoginPage(driver);
    }

    /*********************Sekcja testow****************/

    @Test(priority = 10, enabled = true, description = "")
    public void checkUrlTagiPage() {
        loginPage.logIn();
        publigoTagiPage.goToTagiPage();
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://mmrmqpr585.publigo.onl/wp-admin/edit-tags.php?taxonomy=download_tag&post_type=download",
                "Url is incorrect");
    }

    @Test(priority = 10, enabled = true, description = "")
    public void checkTitleTagiPage() {
        loginPage.logIn();
        publigoTagiPage.goToTagiPage();
        Assert.assertEquals(driver.getTitle(), "Tagi ‹ Platforma kursów online 2 — WordPress",
                "Title is incorrect");
    }



}

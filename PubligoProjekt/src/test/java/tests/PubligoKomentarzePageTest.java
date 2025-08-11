package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PubligoKomentarzePage;
import pages.PubligoWpisyPage;


public class PubligoKomentarzePageTest extends TestBase {

    /**************Sekcja techniczna**************/
    //inicyalizacja strony Ankiety
    private PubligoKomentarzePage publigoKomentarzePage;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        //Inicjalizacja Ankieta Page
        publigoKomentarzePage = new PubligoKomentarzePage(driver);
        loginPage = new LoginPage(driver);
    }

    /*********************Sekcja testow****************/

    @Test(priority = 10, enabled = true, description = "")
    public void checkUrlKomentarzePage() {
        loginPage.logIn();
        publigoKomentarzePage.goToKomentarzePage();
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://mmrmqpr585.publigo.onl/wp-admin/edit-comments.php",
                "Url is incorrect");
    }

    @Test(priority = 10, enabled = true, description = "")
    public void checkTitleKomentarzePage() {
        loginPage.logIn();
        publigoKomentarzePage.goToKomentarzePage();
        Assert.assertEquals(driver.getTitle(), "Komentarze ‹ Platforma kursów online 2 — WordPress",
                "Title is incorrect");
    }



}

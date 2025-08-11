package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PubligoKomentarzePage;
import pages.PubligoUzytkownicyPage;


public class PubligoUzytkownicyPageTest extends TestBase {

    /**************Sekcja techniczna**************/
    //inicyalizacja strony Ankiety
    private PubligoUzytkownicyPage publigoUzytkownicyPage;
    private LoginPage loginPage;


    @BeforeMethod
    public void setUp() {
        super.setUp();
        //Inicjalizacja Ankieta Page
        publigoUzytkownicyPage = new PubligoUzytkownicyPage(driver);
        loginPage = new LoginPage(driver);
    }

    /*********************Sekcja testow****************/

    @Test(priority = 10, enabled = true, description = "")
    public void checkUrlUzytkownicyPage() {
        loginPage.logIn();
        publigoUzytkownicyPage.goToUzytkownicyPage();
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://mmrmqpr585.publigo.onl/wp-admin/admin.php?page=wp-idea-users",
                "Url is incorrect");
    }

    @Test(priority = 20, enabled = true, description = "")
    public void checkTitleUzytkownicyPage() {
        loginPage.logIn();
        publigoUzytkownicyPage.goToUzytkownicyPage();
        Assert.assertEquals(driver.getTitle(), "Użytkownicy ‹ Platforma kursów online 2 — WordPress",
                "Title is incorrect");
    }

    @Test(priority = 20, enabled = true, description = "")
    public void addingNewUserCheck() {
        loginPage.logIn();
        publigoUzytkownicyPage.goToUzytkownicyPage();
        publigoUzytkownicyPage.addNewUser();
        publigoUzytkownicyPage.fillFormularzDodaniaUzytkownika();
        publigoUzytkownicyPage.filtrujUzytkownikow();

        Assert.assertTrue(publigoUzytkownicyPage.checkIfAddedUserIsVisible());

        publigoUzytkownicyPage.deleteAddedUser();

    }



}

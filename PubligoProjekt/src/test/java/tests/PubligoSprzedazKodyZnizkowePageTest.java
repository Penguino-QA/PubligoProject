package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PubligoKategoriePage;
import pages.PubligoSprzedazKodyZnizkowePage;
import pages.PubligoSprzedazPage;


public class PubligoSprzedazKodyZnizkowePageTest extends TestBase {

    /**************Sekcja techniczna**************/
    //inicyalizacja strony Ankiety
    private PubligoSprzedazPage publigoSprzedazPage;
    private LoginPage loginPage;
    private PubligoSprzedazKodyZnizkowePage publigoSprzedazKodyZnizkowePage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        //Inicjalizacja Ankieta Page
        publigoSprzedazPage = new PubligoSprzedazPage(driver);
        loginPage = new LoginPage(driver);
        publigoSprzedazKodyZnizkowePage = new PubligoSprzedazKodyZnizkowePage(driver);
    }

    /*********************Sekcja testow****************/

    @Test(priority = 10, enabled = true, description = "")
    public void addingNewCode() {
        loginPage.logIn();
        publigoSprzedazPage.goToSprzedazPage();
        publigoSprzedazKodyZnizkowePage.goToKodyZnizkowePage();
        publigoSprzedazKodyZnizkowePage.clickDodajKodZnizkowyButton();
        publigoSprzedazKodyZnizkowePage.fillFormularzAndSubmit();
        publigoSprzedazKodyZnizkowePage.filter();
        Assert.assertTrue(publigoSprzedazKodyZnizkowePage.checkIfAddedCodeIsVisible(), "Kod nie dodany");
        publigoSprzedazKodyZnizkowePage.deleteAddedTestCode();
    }



}

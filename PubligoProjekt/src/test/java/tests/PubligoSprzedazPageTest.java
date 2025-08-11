package tests;



import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PubligoSprzedazPage;




public class PubligoSprzedazPageTest extends TestBase {

    /**************Sekcja techniczna**************/
    //inicyalizacja strony Ankiety
    private PubligoSprzedazPage publigoSprzedazPage;
    private LoginPage loginPage;




    @BeforeMethod
    public void setUp() {
        super.setUp();
        //Inicjalizacja Ankieta Page
        publigoSprzedazPage = new PubligoSprzedazPage(driver);
        loginPage = new LoginPage(driver);
    }

    /*********************Sekcja testow****************/

    @Test(priority = 10, enabled = true, description = "")
    public void checkUrlSprzedazPage() {
        loginPage.logIn();
        publigoSprzedazPage.goToSprzedazPage();
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://mmrmqpr585.publigo.onl/wp-admin/admin.php?page=wp-idea-payment-history",
                "Url is incorrect");
    }

    @Test(priority = 10, enabled = true, description = "")
    public void checkTitleSprzedazPage() {
        loginPage.logIn();
        publigoSprzedazPage.goToSprzedazPage();
        Assert.assertEquals(driver.getTitle(), "Zamówienia ‹ Platforma kursów online 2 — WordPress",
                "Title is incorrect");
    }

    @Test(priority = 30, enabled = true, description = "")
    public void checkIfZamowienieWTokuIsCreated()  {
        loginPage.logIn();
        publigoSprzedazPage.goToSprzedazPage();
        publigoSprzedazPage.clickDodajZamowienie();
        publigoSprzedazPage.fillPlatnoscFormularz();
        publigoSprzedazPage.selectPlatnoscWTokuAndSubmit();
        publigoSprzedazPage.clickFiltryButton();
        publigoSprzedazPage.fillFilterInputs();
        Assert.assertTrue(publigoSprzedazPage.checkIfAddedTransactionIsVisible(), "Transakcja nie dodana!");
    }

    @Test(priority = 30, enabled = false, description = "")
    public void checkIfZamowienieZakonczoneIsCreated() {
        loginPage.logIn();
        publigoSprzedazPage.goToSprzedazPage();
        publigoSprzedazPage.clickDodajZamowienie();
        publigoSprzedazPage.fillPlatnoscFormularz();
        publigoSprzedazPage.selectPlatnoscZakonczoneAndSubmit();
    }

    @Test(priority = 30, enabled = false, description = "")
    public void checkIfZamowienieZakonczonePrzedsprzedazIsCreated() {
        loginPage.logIn();
        publigoSprzedazPage.goToSprzedazPage();
        publigoSprzedazPage.clickDodajZamowienie();
        publigoSprzedazPage.fillPlatnoscFormularz();
        publigoSprzedazPage.selectPlatnoscZakonczonePrzedsprzedazAndSubmit();
    }

    @Test(priority = 30, enabled = false, description = "")
    public void checkIfZamowienieZwroconeIsCreated() {
        loginPage.logIn();
        publigoSprzedazPage.goToSprzedazPage();
        publigoSprzedazPage.clickDodajZamowienie();
        publigoSprzedazPage.fillPlatnoscFormularz();
        publigoSprzedazPage.selectPlatnoscZwroconeAndSubmit();
    }

    @Test(priority = 30, enabled = false, description = "")
    public void checkIfZamowienieBledneIsCreated() {
        loginPage.logIn();
        publigoSprzedazPage.goToSprzedazPage();
        publigoSprzedazPage.clickDodajZamowienie();
        publigoSprzedazPage.fillPlatnoscFormularz();
        publigoSprzedazPage.selectPlatnoscBledneAndSubmit();
    }

    @Test(priority = 30, enabled = false, description = "")
    public void checkIfZamowieniePorzuconeIsCreated() {
        loginPage.logIn();
        publigoSprzedazPage.goToSprzedazPage();
        publigoSprzedazPage.clickDodajZamowienie();
        publigoSprzedazPage.fillPlatnoscFormularz();
        publigoSprzedazPage.selectPlatnoscPorzuconeAndSubmit();
    }

    @Test(priority = 30, enabled = false, description = "")
    public void checkIfZamowienieOdwolaneIsCreated() {
        loginPage.logIn();
        publigoSprzedazPage.goToSprzedazPage();
        publigoSprzedazPage.clickDodajZamowienie();
        publigoSprzedazPage.fillPlatnoscFormularz();
        publigoSprzedazPage.selectPlatnoscOdwolaneAndSubmit();
    }

}

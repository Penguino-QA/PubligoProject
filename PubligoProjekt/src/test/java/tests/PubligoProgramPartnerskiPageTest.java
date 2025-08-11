package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PubligoAnkietyPage;
import pages.PubligoProgramPartnerskiPage;


public class PubligoProgramPartnerskiPageTest extends TestBase {

    /**************Sekcja techniczna**************/
    //inicyalizacja strony Ankiety
    private PubligoProgramPartnerskiPage publigoProgramPartnerskiPage;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        //Inicjalizacja Ankieta Page
        publigoProgramPartnerskiPage = new PubligoProgramPartnerskiPage(driver);
        loginPage = new LoginPage(driver);
    }

    /*********************Sekcja testow****************/

    @Test(priority = 10, enabled = true, description = "")
    public void checkUrlProgramPartnerskiPage() {
        loginPage.logIn();
        publigoProgramPartnerskiPage.goToProgramPartnerskiPage();
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://mmrmqpr585.publigo.onl/wp-admin/admin.php?page=wp-idea-affiliate-program-partners",
                "Url is incorrect");
    }

    @Test(priority = 10, enabled = true, description = "")
    public void checkTitleProgramPartnerskiPage() {
        loginPage.logIn();
        publigoProgramPartnerskiPage.goToProgramPartnerskiPage();
        Assert.assertEquals(driver.getTitle(), "Partnerzy ‹ Platforma kursów online 2 — WordPress",
                "Title is incorrect");
    }



}

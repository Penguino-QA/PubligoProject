package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PubligoPomocPage;


public class PubligoPomocPageTest extends TestBase {

    /**************Sekcja techniczna**************/
    //inicyalizacja strony Ankiety
    private PubligoPomocPage publigoPomocPage;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        //Inicjalizacja Ankieta Page
        publigoPomocPage = new PubligoPomocPage(driver);
        loginPage = new LoginPage(driver);
    }

    /*********************Sekcja testow****************/

    @Test(priority = 10, enabled = true, description = "")
    public void checkUrlPomocPage() {
        loginPage.logIn();
        publigoPomocPage.goToPomocPage();
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://mmrmqpr585.publigo.onl/wp-admin/admin.php?page=wp-idea-support",
                "Url is incorrect");
    }

    @Test(priority = 10, enabled = true, description = "")
    public void checkTitlePomocPage() {
        loginPage.logIn();
        publigoPomocPage.goToPomocPage();
        Assert.assertEquals(driver.getTitle(), "Pomoc ‹ Platforma kursów online 2 — WordPress",
                "Title is incorrect");
    }



}

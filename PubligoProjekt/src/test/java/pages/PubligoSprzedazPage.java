package pages;

import config.PropertiesReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class PubligoSprzedazPage {
    /*************sekcja techniczna************/
    private WebDriver driver;





    public PubligoSprzedazPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /*********repozytorium webelementow na stronie**********/

    @FindBy(id = "user_login")
    private WebElement loginInput;

    @FindBy(id = "user_pass")
    private WebElement passwordInput;

    @FindBy(id = "wp-submit")
    private WebElement submitButton;

    @FindBy(xpath = "//*[@id=\"toplevel_page_wp-idea-payment-history\"]/a/div[2]")
    private WebElement sprzedazMenu;

    @FindBy(xpath = "//*[@id=\"table-view-container\"]/div[1]/div[1]/a")
    private WebElement dodajZamowienieButton;

    @FindBy(className = "edd-mp-download-select")
    private WebElement wybierzProdukt;

    @FindBy(id = "edd-mp-user")
    private WebElement eMailLubIdInput;

    @FindBy(name = "first")
    private WebElement imieInput;

    @FindBy(name = "last")
    private WebElement nazwiskoInput;

    @FindBy(id = "edd-mp-amount")
    private WebElement kwotaInput;

    @FindBy(name = "status")
    private WebElement statusPlarnosci;

    @FindBy(id = "submit")
    private WebElement utworzPlatnoscButton;

    @FindBy(xpath = "//*[@id=\"table-view-container\"]/div[2]/div/table/thead/tr[2]/th/button")
    private WebElement filtryButton;

    @FindBy(xpath = "//*[@id=\"table-view-container\"]/div[2]/div/table/tbody[1]/tr/th[3]/div/input")
    private WebElement imieFilterInput;

    @FindBy(xpath = "//*[@id=\"table-view-container\"]/div[2]/div/table/tbody[1]/tr/th[4]/div/input")
    private WebElement eMailFilterInput;












    /************operacje na webelementach***********/



    public void goToSprzedazPage() {
        sprzedazMenu.click();
    }

    public void clickDodajZamowienie() {
        dodajZamowienieButton.click();
    }
    public void fillPlatnoscFormularz() {
        Select selectProduct = new Select(wybierzProdukt);
        selectProduct.selectByVisibleText("kwef");
        eMailLubIdInput.sendKeys("kapibaratestemail@gmail.com");
        imieInput.sendKeys("Kapibara");
        nazwiskoInput.sendKeys("Test");
        kwotaInput.sendKeys("999");
    }

    public void selectPlatnoscWTokuAndSubmit() {
        Select select = new Select(statusPlarnosci);
        select.selectByValue("pending");
        utworzPlatnoscButton.click();
    }

    public void selectPlatnoscZakonczoneAndSubmit() {
        Select select = new Select(statusPlarnosci);
        select.selectByValue("publish");
        utworzPlatnoscButton.click();
    }

    public void selectPlatnoscZakonczonePrzedsprzedazAndSubmit() {
        Select select = new Select(statusPlarnosci);
        select.selectByValue("future");
        utworzPlatnoscButton.click();
    }

    public void selectPlatnoscZwroconeAndSubmit() {
        Select select = new Select(statusPlarnosci);
        select.selectByValue("refunded");
        utworzPlatnoscButton.click();
    }

    public void selectPlatnoscBledneAndSubmit() {
        Select select = new Select(statusPlarnosci);
        select.selectByValue("failed");
        utworzPlatnoscButton.click();
    }

    public void selectPlatnoscPorzuconeAndSubmit() {
        Select select = new Select(statusPlarnosci);
        select.selectByValue("abandoned");
        utworzPlatnoscButton.click();
    }

    public void selectPlatnoscOdwolaneAndSubmit() {
        Select select = new Select(statusPlarnosci);
        select.selectByValue("revoked");
        utworzPlatnoscButton.click();
    }

    public void clickFiltryButton() {
        filtryButton.click();
    }

    public void fillFilterInputs() {
        imieFilterInput.sendKeys("Kapibara Test");
        eMailFilterInput.sendKeys("kapibaratestemail@gmail.com");
    }

    public boolean checkIfAddedTransactionIsVisible() {
        boolean status = false;
        List<WebElement> rows = driver.findElements(By.linkText("Kapibara Test"));
        int rowsCount = rows.size();

        if(rowsCount == 1) {
            status = true;
        }
        return status;
    }












}

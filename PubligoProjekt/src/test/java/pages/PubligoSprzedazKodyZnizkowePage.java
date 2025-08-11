package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class PubligoSprzedazKodyZnizkowePage {
    /*************sekcja techniczna************/
    private WebDriver driver;
    private WebDriverWait wait;
    private String nazwa = "SuperPenguinRabat";
    private String kod = "CZARNOBIALY";
    private String kwota = "50";
    private String product = "kwef";

    public PubligoSprzedazKodyZnizkowePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /*********repozytorium webelementow na stronie**********/

    @FindBy(linkText = "Kody zniżkowe")
    private WebElement kodyZnizkoweLink;

    @FindBy(linkText = "Dodaj kod zniżkowy")
    private WebElement dodajKodZnizkowyButton;

    @FindBy(id = "edd-name")
    private WebElement nazwaInput;

    @FindBy(id = "edd-code")
    private WebElement kodInput;

    @FindBy(id = "edd-amount")
    private WebElement kwotaInput;

    @FindBy(xpath = "//*[@id=\"products_chosen\"]/ul/li/input")
    private WebElement wybierzProduktyInput;

    @FindBy(xpath = "//*[@id=\"edd-add-discount\"]/p/input[4]")
    private WebElement submitButton;

    @FindBy(xpath = "//*[@id=\"table-view-container\"]/div[2]/div/table/thead/tr[2]/th/button")
    private WebElement filterButton;

    @FindBy(xpath = "//*[@id=\"table-view-container\"]/div[2]/div/table/tbody[1]/tr/th[3]/div/input")
    private WebElement nazwaKoduInput;

    @FindBy(xpath = "//*[@id=\"table-view-container\"]/div[2]/div/table/tbody[2]/tr[1]/td[10]/button")
    private WebElement optionsButton;

    @FindBy(xpath = "//*[@id=\"table-view-container\"]/div[2]/div/table/tbody[2]/tr[1]/td[10]/div/button")
    private WebElement usunButton;

    @FindBy(xpath = "/html/body/div[7]/div/div[2]/div[2]/button[2]")
    private WebElement potwierdzenieUsunButton;







    /************operacje na webelementach***********/

    public void goToKodyZnizkowePage() {
        kodyZnizkoweLink.click();
    }

    public void clickDodajKodZnizkowyButton() {
        dodajKodZnizkowyButton.click();
    }

    public void fillFormularzAndSubmit() {
        nazwaInput.sendKeys(nazwa);
        kodInput.sendKeys(kod);
        kwotaInput.sendKeys(kwota);
        wybierzProduktyInput.sendKeys(product);
        wybierzProduktyInput.sendKeys(Keys.RETURN);
        submitButton.click();
    }

    public void filter() {
        filterButton.click();
        nazwaKoduInput.sendKeys(nazwa);
    }

    public boolean checkIfAddedCodeIsVisible() {
        boolean status = false;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText(nazwa)));
        List<WebElement> rows = driver.findElements(By.linkText(nazwa));
        int rowsCount = rows.size();

        if (rowsCount == 1) {
            status = true;
        }
        return status;
    }

    public void  deleteAddedTestCode() {
        optionsButton.click();
        usunButton.click();
        potwierdzenieUsunButton.click();
    }








}

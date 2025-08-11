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

public class PubligoUzytkownicyPage {
    /*************sekcja techniczna************/
    private WebDriver driver;
    private WebDriverWait wait;
    private String nazwaUzytkownika = "Penguin";
    private String eMailUzytkownika = "PenguintheTest12345Test@testowyemail.com";
    private String imie = "Penguin";
    private String nazwisko = "Penguinowski";
    private String urlUser = "www.pagePenguinoPenguinowski.pl";






    public PubligoUzytkownicyPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    /*********repozytorium webelementow na stronie**********/



    @FindBy(xpath = "//*[@id=\"toplevel_page_wp-idea-users\"]/a/div[2]")
    private WebElement uzytkownicyMenu;

    @FindBy(xpath = "//*[@id=\"table-view-container\"]/div[1]/div[1]/a")
    private WebElement addUserButton;

    @FindBy(id="user_login")
    private WebElement nazwaUzytkownikaInput;

    @FindBy(id = "email")
    private WebElement eMailInput;

    @FindBy(id = "first_name")
    private WebElement imieInput;

    @FindBy(id = "last_name")
    private WebElement nazwiskoInput;

    @FindBy(id = "url")
    private WebElement urlInput;

    @FindBy(id = "locale")
    private WebElement jezykSelect;

    @FindBy(xpath = "//*[@id=\"createuser\"]/table/tbody/tr[7]/td/button")
    private WebElement generujHasloButton;

    @FindBy(id = "createusersub")
    private WebElement dodajUzytkownikaButton;

    @FindBy(xpath = "//*[@id=\"table-view-container\"]/div[2]/div/table/thead/tr[2]/th/button")
    private WebElement filtryButton;

    @FindBy(xpath = "//*[@id=\"table-view-container\"]/div[2]/div/table/tbody[1]/tr/th[3]/div/input")
    private WebElement filterNazwa;

    @FindBy(xpath = "//*[@id=\"table-view-container\"]/div[2]/div/table/tbody[2]/tr[1]/td[8]/button")
    private WebElement optionsButton;

    @FindBy(linkText = "Usuń")
    private WebElement usunButton;

    @FindBy(id = "submit")
    private WebElement deletingSubmitButton;




    /************operacje na webelementach***********/



    public void goToUzytkownicyPage() {
        uzytkownicyMenu.click();
    }

    public void addNewUser() {
        addUserButton.click();
    }

    public void fillFormularzDodaniaUzytkownika() {
        nazwaUzytkownikaInput.sendKeys(nazwaUzytkownika);
        eMailInput.sendKeys(eMailUzytkownika);
        imieInput.sendKeys(imie);
        nazwiskoInput.sendKeys(nazwisko);
        urlInput.sendKeys(urlUser);
        Select select = new Select(jezykSelect);
        select.selectByValue("pl_PL");
        generujHasloButton.click();
        dodajUzytkownikaButton.click();
    }

    public void filtrujUzytkownikow() {
        filtryButton.click();
        filterNazwa.sendKeys(nazwaUzytkownika);

    }

    public boolean checkIfAddedUserIsVisible() {
        boolean status = false;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText(nazwaUzytkownika)));
        List<WebElement> rows = driver.findElements(By.linkText(nazwaUzytkownika));
        int rowsCount = rows.size();

        if (rowsCount == 1) {
            status = true;
        }
        return status;
    }

    public void deleteAddedUser() {
        optionsButton.click();
        usunButton.click();
        deletingSubmitButton.click();
    }




}

package pages;

import config.PropertiesReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    /*************sekcja techniczna************/
    private WebDriver driver;

    private static final String login = PropertiesReader.read("login");
    private static final String password = PropertiesReader.read("password");

    public LoginPage(WebDriver driver) {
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


    /************operacje na webelementach***********/
    public void logIn(){
        loginInput.sendKeys(login);
        passwordInput.sendKeys(password);
        submitButton.click();
    }



    public boolean sprawdzCzyWidocznyJestTextWylogujSie() {
        boolean status = false;

        if(driver.getPageSource().contains("Wyloguj się")){
            status = true;
        }

        return status;
    }





}

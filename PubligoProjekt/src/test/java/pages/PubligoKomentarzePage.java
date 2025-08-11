package pages;

import config.PropertiesReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PubligoKomentarzePage {
    /*************sekcja techniczna************/
    private WebDriver driver;


    public PubligoKomentarzePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /*********repozytorium webelementow na stronie**********/


    @FindBy(xpath = "//*[@id=\"menu-comments\"]/a/div[2]")
    private WebElement komentarzeMenu;






    /************operacje na webelementach***********/



    public void goToKomentarzePage() {
        komentarzeMenu.click();
    }




}

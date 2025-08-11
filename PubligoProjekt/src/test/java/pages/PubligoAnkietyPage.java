package pages;

import config.PropertiesReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PubligoAnkietyPage {
    /*************sekcja techniczna************/
    private WebDriver driver;


    public PubligoAnkietyPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /*********repozytorium webelementow na stronie**********/



    @FindBy(xpath = "//*[@id=\"adminmenu\"]/li[5]/a/div[2]")
    private WebElement ankietyMenu;






    /************operacje na webelementach***********/



    public void goToAnkietyPage() {
        ankietyMenu.click();
    }




}

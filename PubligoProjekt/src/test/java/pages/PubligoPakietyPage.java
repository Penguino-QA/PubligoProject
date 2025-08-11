package pages;

import config.PropertiesReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PubligoPakietyPage {
    /*************sekcja techniczna************/
    private WebDriver driver;


    public PubligoPakietyPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /*********repozytorium webelementow na stronie**********/



    @FindBy(xpath = "//*[@id=\"adminmenu\"]/li[2]/a/div[2]")
    private WebElement pakietyMenu;






    /************operacje na webelementach***********/



    public void goToPakietyPage() {
        pakietyMenu.click();
    }




}

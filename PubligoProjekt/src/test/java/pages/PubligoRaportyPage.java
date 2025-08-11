package pages;

import config.PropertiesReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PubligoRaportyPage {
    /*************sekcja techniczna************/
    private WebDriver driver;


    public PubligoRaportyPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /*********repozytorium webelementow na stronie**********/



    @FindBy(xpath = "//*[@id=\"adminmenu\"]/li[9]/a/div[2]")
    private WebElement raportyMenu;






    /************operacje na webelementach***********/



    public void goToRaportyPage() {
        raportyMenu.click();
    }




}

package pages;

import config.PropertiesReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PubligoMediaPage {
    /*************sekcja techniczna************/
    private WebDriver driver;


    public PubligoMediaPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /*********repozytorium webelementow na stronie**********/



    @FindBy(xpath = "//*[@id=\"menu-media\"]/a/div[2]")
    private WebElement mediaMenu;






    /************operacje na webelementach***********/



    public void goToMediaPage() {
        mediaMenu.click();
    }




}

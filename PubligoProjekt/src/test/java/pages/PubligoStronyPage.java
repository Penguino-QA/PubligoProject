package pages;

import config.PropertiesReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PubligoStronyPage {
    /*************sekcja techniczna************/
    private WebDriver driver;

    public PubligoStronyPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /*********repozytorium webelementow na stronie**********/



    @FindBy(xpath = "//*[@id=\"menu-pages\"]/a/div[2]")
    private WebElement stronyMenu;






    /************operacje na webelementach***********/



    public void goToStronyPage() {
        stronyMenu.click();
    }




}

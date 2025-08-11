package pages;

import config.PropertiesReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PubligoWpisyPage {
    /*************sekcja techniczna************/
    private WebDriver driver;

    public PubligoWpisyPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /*********repozytorium webelementow na stronie**********/



    @FindBy(xpath = "//*[@id=\"menu-posts\"]/a/div[2]")
    private WebElement wpisyMenu;






    /************operacje na webelementach***********/



    public void goToWpisyPage() {
        wpisyMenu.click();
    }




}

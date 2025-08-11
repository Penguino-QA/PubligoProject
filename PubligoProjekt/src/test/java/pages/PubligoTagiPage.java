package pages;

import config.PropertiesReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PubligoTagiPage {
    /*************sekcja techniczna************/
    private WebDriver driver;


    public PubligoTagiPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /*********repozytorium webelementow na stronie**********/



    @FindBy(xpath = "//*[@id=\"adminmenu\"]/li[4]/a/div[2]")
    private WebElement tagiMenu;






    /************operacje na webelementach***********/



    public void goToTagiPage() {
        tagiMenu.click();
    }




}

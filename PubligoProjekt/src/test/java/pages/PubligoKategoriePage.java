package pages;

import config.PropertiesReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PubligoKategoriePage {
    /*************sekcja techniczna************/
    private WebDriver driver;

    public PubligoKategoriePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /*********repozytorium webelementow na stronie**********/



    @FindBy(xpath = "//*[@id=\"adminmenu\"]/li[3]/a/div[2]")
    private WebElement kategorieMenu;






    /************operacje na webelementach***********/



    public void goToKategoriePage() {
        kategorieMenu.click();
    }




}

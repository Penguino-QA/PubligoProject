package pages;

import config.PropertiesReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PubligoZwiekszSprzedazPage {
    /*************sekcja techniczna************/
    private WebDriver driver;

    public PubligoZwiekszSprzedazPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /*********repozytorium webelementow na stronie**********/



    @FindBy(xpath = "//*[@id=\"adminmenu\"]/li[8]/a/div[2]")
    private WebElement zwiekszSprzedazMenu;






    /************operacje na webelementach***********/



    public void goToZwiekszSprzedazPage() {
        zwiekszSprzedazMenu.click();
    }




}

package pages;

import config.PropertiesReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PubligoPomocPage {
    /*************sekcja techniczna************/
    private WebDriver driver;


    public PubligoPomocPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /*********repozytorium webelementow na stronie**********/



    @FindBy(xpath = "//*[@id=\"adminmenu\"]/li[10]/a/div[2]")
    private WebElement pomocMenu;






    /************operacje na webelementach***********/



    public void goToPomocPage() {
        pomocMenu.click();
    }




}

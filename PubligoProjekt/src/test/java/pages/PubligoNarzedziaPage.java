package pages;

import config.PropertiesReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PubligoNarzedziaPage {
    /*************sekcja techniczna************/
    private WebDriver driver;

    public PubligoNarzedziaPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /*********repozytorium webelementow na stronie**********/



    @FindBy(xpath = "//*[@id=\"toplevel_page_wp-idea-tools\"]/a/div[2]")
    private WebElement narzedziaMenu;






    /************operacje na webelementach***********/



    public void goToNarzedziaPage() {
        narzedziaMenu.click();
    }




}

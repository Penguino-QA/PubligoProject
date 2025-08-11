package pages;

import config.PropertiesReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PubligoProgramPartnerskiPage {
    /*************sekcja techniczna************/
    private WebDriver driver;


    public PubligoProgramPartnerskiPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /*********repozytorium webelementow na stronie**********/



    @FindBy(xpath = "//*[@id=\"toplevel_page_wp-idea-affiliate-program\"]/a/div[2]")
    private WebElement programPartnerskiMenu;






    /************operacje na webelementach***********/



    public void goToProgramPartnerskiPage() {
        programPartnerskiMenu.click();
    }




}

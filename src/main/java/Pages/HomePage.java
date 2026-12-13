package Pages;

import BasePage.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage extends BasePage {
    public HomePage(WebDriver driver) {
        super(driver);
    }

    //Locators
    private final By searchBar = By.xpath("//form[@class='search-form']");
    private final By cityButton = By.xpath("//button[@class='chg-app-button chg-app-button--primary chg-app-button--l chg-app-button--breeze chg-app-button--block']");
    private final By allProductsButton = By.xpath("//p[@class='head-categories-menu__subtitle']");
    private final By catalogButton = By.xpath("//button[@class='chg-app-button chg-app-button--primary chg-app-button--l chg-app-button--breeze catalog-btn header-sticky__catalog-menu catalog-btn header-sticky__catalog-menu']");
    //Getters
    public WebElement getSearchBar(){
        return new WebDriverWait(this.driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(this.searchBar));
    }
    public WebElement getCityButton(){
        return new WebDriverWait(this.driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(this.cityButton));
    }

    public WebElement getCatalogButton(){
        return new WebDriverWait(this.driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(this.catalogButton));
    }
    public WebElement getAllProductsButton(){
        return new WebDriverWait(this.driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(this.allProductsButton));
    }
    //Actions
    public void typeTextInSearch(String bookTitle){
        this.getSearchBar().sendKeys(Keys.chord(Keys.CONTROL,"a"),Keys.BACK_SPACE,bookTitle,Keys.ENTER);
        System.out.println("Typed: "+bookTitle);
    }
    public void clickCatalogButton(){
        this.getCatalogButton().click();
        System.out.println("Click catalog button");
    }
    public void clickCityButton(){
        this.getCityButton().click();
        System.out.println("Verify city");
    }
    public void clickAllProductsButton(){
        this.getAllProductsButton().click();
        System.out.println("Click all products button");
    }
    //Methods
    //Method to open URL
    public HomePage bookSearch(){
        this.openUrl("https://www.chitai-gorod.ru/");
        this.typeTextInSearch(query);
        return this;
    }
    //Method to open full catalog page
    public HomePage openCatalog(){
        this.openUrl("https://www.chitai-gorod.ru/");
        System.out.println("\nHOME PAGE\n");
        this.clickCityButton();
        this.clickCatalogButton();
        this.clickAllProductsButton();
        return this;
    }
}

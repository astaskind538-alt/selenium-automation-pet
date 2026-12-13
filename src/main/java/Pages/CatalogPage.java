package Pages;

import BasePage.BasePage;
import model.ProductData;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class CatalogPage extends BasePage {
    public CatalogPage(WebDriver driver) {
        super(driver);
    }
    private final int newMinPriceInt = 100;
    private final int newMaxPriceInt = 1000;
    //Locators
    private final By priceTo = By.xpath("(//input[@class='chg-app-input__control chg-app-input__control--prefix'])[2]");
    private final By cookieButtonAccept = By.xpath("(//div[@class='chg-app-button__content'])[6]");
    private final By dropDownMenu = By.xpath("//button[@class='chg-app-button chg-app-button--primary chg-app-button--m chg-app-button--white']");
    private final By dropDownAsc = By.xpath("//div[@data-testid-item-sort-catalog='priceAsc']");
    private final By dropDownDesc = By.xpath("//div[@data-testid-item-sort-catalog='priceDesc']");
    private final By priceFrom = By.xpath("(//input[@class='chg-app-input__control chg-app-input__control--prefix'])[1]");
    private final By firstProductPrice = By.xpath("(//span[@class='product-card-base__price-value'])[1]");
    private final By allProductsPrices = By.xpath("//span[@class='product-card-base__price-value']");
    private final By allProductsName = By.xpath("//a[@class='product-card-base__title']");
    private final By firstProductName = By.xpath("(//a[@class='product-card-base__title'])[1]");
    private final By firstProductBuyButton = By.xpath("(//button[@class='product-card-actions__main chg-app-button chg-app-button--primary chg-app-button--s chg-app-button--breeze product-card-actions__main--stretch'])[1]");
    private final By cartButton = By.xpath("(//span[@class='header-controls__icon-wrapper'])[4]");
    private final By priceFilterChip = By.xpath("(//div[@class='ui-chips__label'])[1]");

    //Getters
    public WebElement getPriceTo(){
        this.scrollToElement(priceTo);
        return new WebDriverWait(this.driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(this.priceTo));
    }
    public WebElement getCookieButtonAccept(){
        return new WebDriverWait(this.driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(this.cookieButtonAccept));
    }
    public WebElement getPriceFrom(){
        this.scrollToElement(priceFrom);
        return new WebDriverWait(this.driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(this.priceFrom));
    }
    public WebElement getFirstProductPrice(){
        return new WebDriverWait(this.driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(this.firstProductPrice));
    }
    //Массив для всех чисел на странице
    public List<Integer> getProductPrices(){
        List<Integer> prices = new ArrayList<>();
        for (WebElement element : driver.findElements(allProductsPrices)){
            prices.add(parsePrice(element.getText()));
        }
        return prices;
    }
    //Массив для всех названий на странице
    public List<String> getProductNames(){
        List<String> names = new ArrayList<>();
        for (WebElement element : driver.findElements(allProductsName)){
            names.add(element.getText());
        }
        return names;
    }
    public WebElement getFirstProductName(){
        return new WebDriverWait(this.driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(this.firstProductName));
    }
    public WebElement getFirstProductBuyButton(){
        return new WebDriverWait(this.driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(this.firstProductBuyButton));
    }
    public WebElement getCartButton(){
        this.scrollToElement(cartButton);
        return new WebDriverWait(this.driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(this.cartButton));
    }
    public WebElement getPriceFilterChip(){
        scrollToElement(priceFilterChip);
        return new WebDriverWait(this.driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(this.priceFilterChip));
    }
    public WebElement getDropDownMenu(){
        scrollToElement(dropDownMenu);
        return new WebDriverWait(this.driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(this.dropDownMenu));
    }
    public WebElement getDropDownAscSort(){
        return new WebDriverWait(this.driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(this.dropDownAsc));
    }
    public WebElement getDropDownDescSort(){
        return new WebDriverWait(this.driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(this.dropDownDesc));
    }
    //Actions
    public void setMaxPrice(){
        String newMaxPrice = String.valueOf(newMaxPriceInt);
        this.getPriceTo().sendKeys(Keys.chord(Keys.CONTROL, "a"),Keys.BACK_SPACE, newMaxPrice,Keys.ENTER);
        System.out.println("Select new max price= "+newMaxPrice);
    }
    public void setMinPrice(){
        String newMinPrice = String.valueOf(newMinPriceInt);
        this.getPriceFrom().sendKeys(Keys.chord(Keys.CONTROL, "a"),Keys.BACK_SPACE, newMinPrice,Keys.ENTER);
        System.out.println("Select new max price= "+newMinPrice);
    }
    public void clickCartButton(){
        this.getCartButton().click();
        System.out.println("Click to cart");
    }
    public void addFirstProductToCart(){
        new Actions(driver).moveToElement(getFirstProductBuyButton()).click().perform();
        System.out.println("Add first product to cart");
    }
    public void clickCookieButton(){
        this.getCookieButtonAccept().click();
        System.out.println("Accept Cookie");
    }
    public void clickDropDownMenu(){
        this.getDropDownMenu().click();
        System.out.println("Open Drop Down");
    }
    public void clickDropDownAscSort(){
        this.getDropDownAscSort().click();
        System.out.println("Select asc sort");
    }
    public void clickDropDownDescSort(){
        this.getDropDownDescSort().click();
        System.out.println("Select desc sort");
    }

    public void selectDropDownAsc(){
        this.clickDropDownMenu();
        this.clickDropDownAscSort();
        System.out.println("Asc sort was selected");
    }
    public void selectDropDownDesc(){
        this.clickDropDownMenu();
        this.clickDropDownDescSort();
        System.out.println("Desc sort was selected");
    }
    public String getFirstProductNameText(){
        return this.getFirstProductName().getText();
    }
    public String getFirstProductPriceText(){
        return this.getFirstProductPrice().getText();
    }
    public String getPriceFilterChipText(){
        return this.getPriceFilterChip().getText();
    }

    //Methods

    //Get data from first product in catalog
    public ProductData getFirstProductData(){
        String name = getFirstProductNameText();
        String price = getFirstProductPriceText();
        System.out.println("First product price = "+price+" and name = "+name);
        return new ProductData(name,price);
    }

    //Add first product to cart and go to cart page
    public CatalogPage addProductToCart(){
        System.out.println("CATALOG PAGE");
        this.clickCookieButton();
        this.addFirstProductToCart();
        this.clickCartButton();
        System.out.println("Go to cart");
        return this;
    }

    //Check price filter
    public CatalogPage checkPriceFilter(){
        System.out.println("Catalog");
        this.setMinPrice();
        this.setMaxPrice();
        this.assertPricesInRange(getProductPrices(), newMinPriceInt,newMaxPriceInt);
        return this;
    }
    //Check price filter chip
    public CatalogPage checkPriceChip(){
        System.out.println("CATALOG PAGE");
        this.setMinPrice();
        this.setMaxPrice();
        new WebDriverWait(this.driver,Duration.ofSeconds(5));
        String expectedChipText = "Цена от "+newMinPriceInt+" до "+newMaxPriceInt;
        this.assertText(getPriceFilterChipText(),expectedChipText);
        System.out.println("Text of the price chip is correct");
        return this;
    }
    //Check ASC sort
    public CatalogPage checkAscSort() throws InterruptedException {
        System.out.println("CATALOG PAGE");
        this.selectDropDownAsc();
        System.out.println("Список " + getProductPrices());
        this.assertPriceAsc(getProductPrices());
        return this;
    }
    //Check DESC sort
    public CatalogPage checkDescSort() throws InterruptedException {
        System.out.println("CATALOG PAGE");
        this.selectDropDownDesc();
        System.out.println("Список " + getProductPrices());
        this.assertPriceDesc(getProductPrices());
        return this;
    }
    //Проверка выдачи по поисковому запросу
    public CatalogPage checkSearchResults(){
        System.out.println("CATALOG PAGE");
        List<String> names = getProductNames();
        List<String> bad = findNamesWithoutText(names,query);
        Assert.assertTrue(bad.isEmpty(), "Названия без "+ query+ ": "+bad);
        return  this;
    }
}

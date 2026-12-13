package Pages;

import BasePage.BasePage;
import model.ProductData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {
    public CartPage(WebDriver driver) {
        super(driver);
    }
    //Locators
    private final By firstProductPriceCart = By.xpath("(//span[@class='product-price__price product-price__price--with-old'])[1]");
    private final By allProductPricesCart = By.xpath("//span[@class='product-price__price product-price__price--with-old']");
    private final By firstProductNameCart = By.xpath("(//div[@class='product-cart-title__head'])[1]");
    private final By totalPriceCart = By.xpath("(//div[@class='info-item__value'])[3]");
    private final By checkoutButton = By.xpath("//button[@class='chg-app-button chg-app-button--primary chg-app-button--l chg-app-button--breeze chg-app-button--block']");
    private final By cartPageTitle = By.xpath("//h1[@class='cart-page__title']");
    //Getters
    public WebElement getCartPageTitle(){
        return new WebDriverWait(this.driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(this.cartPageTitle));
    }
    public WebElement getFirstProductPriceCart(){
        return new WebDriverWait(this.driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(this.firstProductPriceCart));
    }
    public WebElement getFirstProductNameCart(){
        return new WebDriverWait(this.driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(this.firstProductNameCart));
    }
    public WebElement getTotalPriceCart(){
        return new WebDriverWait(this.driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(this.totalPriceCart));
    }
    public WebElement getCheckoutButton(){
        return new WebDriverWait(this.driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(this.checkoutButton));
    }
    public List<Integer> getAllProductCartPrices(){
        List<Integer> pricesCart = new ArrayList<>();
        for (WebElement element : driver.findElements(allProductPricesCart)){
            pricesCart.add(parsePrice(element.getText()));
        }
        return pricesCart;
    }
    //Actions
    public String getFirstProductNameCartText(){
        return this.getFirstProductNameCart().getText();
    }
    public int getFirstProductPriceCartNum(){
        return this.parsePrice(getFirstProductPriceCart().getText());
    }
    public String getFirstProductPriceCartText(){
        return this.getFirstProductPriceCart().getText();
    }

    public int getTotalPrice(){
        return this.parsePrice(getTotalPriceCart().getText());
    }

    public void clickCheckoutButton(){
        this.getCheckoutButton().click();
        System.out.println("Go to checkout");
    }
    public String getCartPageTitleText(){
        return this.getCartPageTitle().getText();
    }

    public boolean firstProductNameMatches(ProductData productData){
        return getFirstProductNameCartText().equals(productData.getProductName());
    }
    public boolean firstProductPriceMatches(ProductData productData){
        return getFirstProductPriceCartText().equals(productData.getProductPrice());
        }



    //Methods
    //Check totalPrice
    public CartPage checkTotalPrice(){
        this.assertPriceTotal(getAllProductCartPrices(), getTotalPrice());
        return this;
    }
    //Завершение покупки(Дальше нужна авторизация)
    public CartPage goToCheckout() throws IOException {
        System.out.println("CART PAGE");
        this.assertText(getCartPageTitleText(), "Корзина");
        this.checkTotalPrice();
        System.out.println("Good cart");
        this.clickCheckoutButton();
        this.takeScreenShot();
        return this;
    }
}

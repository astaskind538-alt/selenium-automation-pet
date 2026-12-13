package BasePage;


import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.apache.commons.io.FileUtils;


import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected String query = "война";// Переменная с названием текста поиска

    public BasePage(WebDriver driver){
        this.driver=driver;
        this.wait=new WebDriverWait(this.driver, Duration.ofSeconds(15));
    }
    //Method to open URL
    public void openUrl(String url){
        driver.get(url);
        System.out.println("Url adres = "+ url);
    }
    //Methods to assert text
    public void assertTextContains(String actualText, String substring){
        Assert.assertTrue(actualText.contains(substring), "The text of sub string is wrong. Expect:"+substring+"Get: "+actualText);
        System.out.println();
    }
    public void assertText(String actualText, String expectedText){
        Assert.assertTrue(actualText.contains(expectedText), "The text of sub string is wrong. Expect:"+expectedText+"Get: "+actualText);
        System.out.println("Good text"+actualText+"="+expectedText);
    }

    //Method to get current URL
     public String getCurrentUrl(){
        String currentUrl = driver.getCurrentUrl();
        return currentUrl;
    }

    //Method to check URL
    public void checkUrl(String expectedUrl){
        Assert.assertEquals(getCurrentUrl(), expectedUrl, "URL missmatch. User get:"+getCurrentUrl());
        System.out.println("Good URL");
    }

    //Method to scroll to the element
    public void scrollToElement(By locator){

        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",element);

    }

    //Parse Product prices
    protected int parsePrice(String priceText){
        String digit = priceText.replaceAll("[^0-9]","");
        return Integer.parseInt(digit);
    }
    // Проверка результатов фильтра мин и макс цены
    public void assertPricesInRange(List<Integer> prices, int min, int max){
        Assert.assertFalse(prices.isEmpty(), "List is Empty");
        for (int price : prices){
            Assert.assertTrue(price>=min && price<=max,"Price is out of range");
        }
        System.out.println("All prices are in range");
    }
    //Проверка сортировки по убыванию
    public void assertPriceAsc(List<Integer> prices){
        Assert.assertFalse(prices.isEmpty(), "List is Empty");
        for (int i = 1; i < prices.size(); i++) {
            Assert.assertTrue(prices.get(i-1)<=prices.get(i),"Sort is not correct");
        }
        System.out.println("Список отсортирован корректно, по возрастанию");
    }
    //Проверка сортировки по возрастанию
    public void assertPriceDesc(List<Integer> prices){
        Assert.assertFalse(prices.isEmpty(), "List is Empty");
        for (int i = 1; i < prices.size(); i++) {
            Assert.assertTrue(prices.get(i-1)>=prices.get(i),"Sort is not correct");
        }
        System.out.println("Список отсортирован корректно, по убыванию");
    }
    //Создание массива с некорректными названиями
    public List<String> findNamesWithoutText(List<String> names,String text){
        List<String>bad=new ArrayList<>();
        for (String name:names){
            if (!name.toLowerCase().contains(text.toLowerCase())){
                bad.add(name);
            }
        }
        return bad;
    }
    //Проверка суммы в корзине
    public void assertPriceTotal(List<Integer> prices, int totalPrice){
        int sum = 0;
        for (int price : prices){
            sum += price;
        }
        Assert.assertEquals(sum,totalPrice,"Total price is not correct");
        System.out.println("Good total price");
    }
    //Method for taking screenshots
    public void takeScreenShot() throws IOException {
        LocalDateTime nowDate = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH-mm-ss_dd-MM-yy");
        String timeStamp = nowDate.format(formatter);
        TakesScreenshot scrnshot= (TakesScreenshot)driver;
        File scrnfile = scrnshot.getScreenshotAs(OutputType.FILE);
        File dstfile = new File("src/main/screenshots"+timeStamp+".png");
        FileUtils.copyFile(scrnfile,dstfile);
    }

}

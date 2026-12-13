package BaseTest;

import DriverFactory.*;
import Pages.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Optional;

public class BaseTest {
    // protected: видны в наследниках (в тестах)
    protected WebDriver driver;
    protected HomePage homePage;
    protected CartPage cartPage;
    protected CatalogPage catalogPage;

    @BeforeMethod // TestNG запустит этот метод ПЕРЕД каждым @Test
    @Parameters("browser") // возьми параметр «browser» из testng.xml
    public void setUp(@Optional("chrome") String browser) {
// @Optional("chrome"): если параметра нет (запускаешь тест прямо из IDE), будет chrome
        driver = DriverFactory.createDriver(browser); // просим фабрику открыть браузер
        this.homePage = new HomePage(driver);
        this.cartPage = new CartPage(driver);
        this.catalogPage = new CatalogPage(driver);
    }

    @AfterMethod(alwaysRun = true) // ПОСЛЕ каждого теста; alwaysRun: даже если тест упал
    public void tearDown() {
        if (driver != null) { // проверка: браузер вообще был открыт?
            driver.quit(); // закрыть браузер полностью (close() закрывает только одно окно)
        }
    }
}

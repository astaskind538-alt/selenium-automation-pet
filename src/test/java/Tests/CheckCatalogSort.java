package Tests;

import BaseTest.BaseTest;
import org.testng.annotations.Test;

public class CheckCatalogSort extends BaseTest {
    //Тесты на сортировку товаров на странице и фильтра цены(На сайте есть баг, поэтому оба падают по ассерту)
    @Test
    public void verifyOfSort() throws InterruptedException {
        homePage.openCatalog();
        catalogPage.checkAscSort();
        catalogPage.checkDescSort();
    }
    @Test
    public void verifyPriceFilter(){
        homePage.openCatalog();
        catalogPage.checkPriceFilter();
        catalogPage.checkPriceChip();
    }
}

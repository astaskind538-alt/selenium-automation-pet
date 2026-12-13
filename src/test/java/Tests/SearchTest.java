package Tests;

import BaseTest.BaseTest;
import org.testng.annotations.Test;

public class SearchTest extends BaseTest {
    //Проверка выдачи поискового запроса
    @Test
    public void verifySearchResult()  {
        homePage.bookSearch();
        catalogPage.checkSearchResults();
    }
}

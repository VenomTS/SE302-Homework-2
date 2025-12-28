package me.venomts.pages;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;

class SweetsPageTest
{
    private static final String PageURL = "https://sweetshop.netlify.app/sweets";

    private static Playwright _playwright;
    private static Browser _browser;
    private static SweetsPage _sweetsPage;

    private BrowserContext _context;
    private Page _page;

    // The program was tested with this value for slow motion, and it worked correctly
    // If tests that are not marked as "should fail" fail, increase this value
    private static final int SLOW_MO = 1;

    @BeforeAll
    static void LaunchBrowser()
    {
        _playwright = Playwright.create();
        _browser = _playwright.chromium().launch(new BrowserType.LaunchOptions().setSlowMo(SLOW_MO));
    }

    @AfterAll
    static void CloseBrowser()
    {
        _playwright.close();
    }

    @BeforeEach
    void CreateContextAndPage()
    {
        _context = _browser.newContext();
        _page = _context.newPage();
        _page.navigate(PageURL);
        _sweetsPage = new SweetsPage(_page);
    }

    @AfterEach
    void CloseContext()
    {
        _context.close();
    }

    @Test
    @DisplayName("Adding items to basket")
    void AddToBasketTest()
    {
        AddTestItemsToBasket();
        _sweetsPage.AssertItemsAddedToBasket();
    }

    /*
    This test behaves weirdly
    It SHOULD fail, but once it passed
    */
    @Test
    @DisplayName("Removing an item from basket")
    void RemoveFromBasketTest()
    {
        AddTestItemsToBasket();
        _sweetsPage.AssertItemRemovedFromBasket("Bubbly");
    }

    // This test should fail
    @Test
    @DisplayName("Verifying if Standard Shipping is updating price correctly")
    void StandardShippingTest()
    {
        AddTestItemsToBasket();
        _sweetsPage.AssertStandardShipping();
    }

    private void AddTestItemsToBasket()
    {
        _sweetsPage.AddToBasket("Chocolate Cups", 1);
        _sweetsPage.AddToBasket("Bubbly", 3);
        _sweetsPage.AddToBasket("Sherbert Straws", 2);
    }

}
package me.venomts.pages;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;

class LoginPageTest
{
    private static final String PageURL = "https://sweetshop.netlify.app/login";

    private static Playwright _playwright;
    private static Browser _browser;
    private static LoginPage _loginPage;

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
        _loginPage = new LoginPage(_page);
    }

    @AfterEach
    void CloseContext()
    {
        _context.close();
    }

    @Test
    @DisplayName("Logging in with valid credentials")
    void LoginPositiveTest()
    {
        String mail = "test@user.com";
        String password = "myPassword";
        _loginPage.Login(mail, password);
        _loginPage.AssertLoggedIn(mail);
    }

    @Test
    @DisplayName("Logging in with invalid email")
    void LoginInvalidMailTest()
    {
        String mail = "@.";
        String password = "myPassword";
        _loginPage.Login(mail, password);
        _loginPage.AssertInvalidMail();
    }

    @Test
    @DisplayName("Logging in with empty password")
    void LoginInvalidPasswordTest()
    {
        String mail = "test@user.com";
        String password = "";
        _loginPage.Login(mail, password);
        _loginPage.AssertInvalidPassword();
    }

    // This test should fail
    @Test
    @DisplayName("Visiting Facebook page")
    void GoToFacebookTest()
    {
        _loginPage.GoToFacebook();
        _loginPage.AssertFacebookRedirect();
    }

    // This test should fail
    @Test
    @DisplayName("Visiting X page")
    void GoToXTest()
    {
        _loginPage.GoToX();
        _loginPage.AssertXRedirect();
    }

    // This test should fail
    @Test
    @DisplayName("Visiting LinkedIn page")
    void GoToLinkedInTest()
    {
        _loginPage.GoToLinkedIn();
        _loginPage.AssertLinkedInRedirect();
    }

}
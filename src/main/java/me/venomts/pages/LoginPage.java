package me.venomts.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginPage
{
    private Page _page;

    private Locator _email;
    private Locator _password;
    private Locator _loginButton;
    private Locator _facebookButton;
    private Locator _xButton;
    private Locator _linkedInButton;

    public LoginPage(Page page)
    {
        _page = page;
        _email = _page.locator("#exampleInputEmail");
        _password = _page.locator("#exampleInputPassword");
        _loginButton = _page.locator(".btn-primary");
        _facebookButton = _page.getByAltText("facebook");
        _xButton = _page.getByAltText("twitter");
        _linkedInButton = _page.getByAltText("linkedin");
    }

    public void Login(String mail, String password)
    {
        _email.fill(mail);
        _password.fill(password);
        _loginButton.click();
    }

    public void GoToFacebook()
    {
        _facebookButton.click();
    }
    public void GoToX()
    {
        _xButton.click();
    }
    public void GoToLinkedIn()
    {
        _linkedInButton.click();
    }

    public void AssertLoggedIn(String mail)
    {
        Locator welcomeBack = _page.getByText("Welcome back");
        assertThat(welcomeBack).containsText(mail);
    }

    public void AssertInvalidMail()
    {
        Locator invalidMail = _page.getByText("Please enter a valid email address");
        assertThat(invalidMail).isVisible();
    }

    public void AssertInvalidPassword()
    {
        Locator invalidPassword = _page.getByText("Please enter a valid password");
        assertThat(invalidPassword).isVisible();
    }

    public void AssertFacebookRedirect()
    {
        assertThat(_page).hasURL("facebook.com");
    }

    public void AssertXRedirect()
    {
        assertThat(_page).hasURL("x.com");
    }

    public void AssertLinkedInRedirect()
    {
        assertThat(_page).hasURL("linkedin.com");
    }
}

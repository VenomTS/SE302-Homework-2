package me.venomts.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.HashMap;

public class SweetsPage
{
    private Page _page;
    private final HashMap<String, Integer> _basketItems;

    public SweetsPage(Page page)
    {
        _page = page;
        _basketItems = new HashMap<>();
    }

    public void AddToBasket(String itemName, int count)
    {
        Locator card = _page.getByText(itemName).locator("..").locator("..");
        Locator button = card.getByText("Add to Basket");
        button.click(new Locator.ClickOptions().setClickCount(count));
        _basketItems.put(itemName, count);
    }

    public void AssertItemsAddedToBasket()
    {
        BasketPage basketPage = new BasketPage(_page);

        basketPage.AssertItemsInBasket(_basketItems);
        basketPage.AssertPriceTotal(2.80);
    }

    public void AssertItemRemovedFromBasket(String itemName)
    {
        BasketPage basketPage = new BasketPage(_page);

        basketPage.RemoveItemFromBasket(itemName);
        basketPage.AssertRemovedFromBasket(itemName);
        basketPage.AssertPriceTotal(2.50);
    }

    public void AssertStandardShipping()
    {
        BasketPage basketPage = new BasketPage(_page);

        basketPage.SetStandardShipping();
        basketPage.AssertStandardShipping();
    }
}

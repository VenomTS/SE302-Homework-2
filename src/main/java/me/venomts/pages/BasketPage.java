package me.venomts.pages;

import com.microsoft.playwright.Dialog;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.HashMap;
import java.util.Map;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BasketPage
{
    private final Page _page;
    private static final String BasketURL = "https://sweetshop.netlify.app/basket";

    private static Locator _basketItems;

    public BasketPage(Page page)
    {
        _page = page;
        _page.navigate(BasketURL);
        _basketItems = _page.locator("#basketItems > *");
    }

    public void AssertItemsInBasket(HashMap<String, Integer> items)
    {
        for(int i = 0; i < _basketItems.count() - 1; i++)
        {
            Locator item = _basketItems.nth(i);
            boolean found = false;
            for(Map.Entry<String, Integer> entry : items.entrySet())
            {
                String name = entry.getKey();
                int count = entry.getValue();
                if(!item.textContent().contains(name))
                    continue;

                found = true;
                assertThat(item).containsText("x " + count);
            }

            // Don't know how to trigger the NotFound assertion, so this is a workaround
            if(!found)
                assertThat(item).isEmpty();
        }
    }

    public void AssertPriceTotal(double price)
    {
        Locator priceTotal = _basketItems.last();
        assertThat(priceTotal).containsText(String.valueOf(price));
    }

    public void AssertRemovedFromBasket(String itemName)
    {
        for(int i = 0; i < _basketItems.count(); i++)
        {
            Locator item = _basketItems.nth(i);
            if(!item.textContent().contains(itemName))
                continue;

            assertThat(item).isEmpty();
        }
    }

    public void RemoveItemFromBasket(String itemName)
    {
        for(int i = 0; i < _basketItems.count(); i++)
        {
            Locator item = _basketItems.nth(i);
            if(!item.textContent().contains(itemName))
                continue;

            Locator deleteButton = item.getByText("Delete Item");
            deleteButton.click(new Locator.ClickOptions().setForce(true));

            _page.onceDialog(Dialog::accept);
            break;
        }
    }

    public void SetStandardShipping()
    {
        Locator standardShipping = _page.getByText("Standard Shipping");
        standardShipping.click();
    }

    public void AssertStandardShipping()
    {
        AssertPriceTotal(2.8 + 1.99);
    }
}

package PageObjects;

import AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPage extends AbstractComponent {

    WebDriver driver;

    public CartPage(WebDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }


    @FindBy(css = "[data-test='inventory-item'] a")
    List<WebElement> productsInCart;

    @FindBy(css= "[data-test='checkout']")
    WebElement buttonCheckout;



    public Boolean verifyProductInCartByName(String productName){
        //productsInCart.stream().map(product -> product.getText()).forEach(text -> System.out.println(text));
        boolean matchResult = productsInCart.stream().anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productName));
        return matchResult;
    }

    public CheckoutDataPage goToCheckOutData(){
        buttonCheckout.click();
        CheckoutDataPage checkoutDataPage = new CheckoutDataPage(driver);
        return checkoutDataPage;
    }


}

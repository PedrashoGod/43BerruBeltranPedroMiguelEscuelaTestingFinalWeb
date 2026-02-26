package page;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;

public class SaucePage extends PageObject {

    // ELEMENTOS LOGIN

    @FindBy(id = "user-name")
    WebElementFacade username;

    @FindBy(id = "password")
    WebElementFacade password;

    @FindBy(id = "login-button")
    WebElementFacade loginButton;

    @FindBy(css = "h3[data-test='error']")
    WebElementFacade loginError;

    // ELEMENTOS INVENTARIO

    @FindBy(className = "title")
    WebElementFacade pageTitle;

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    WebElementFacade addBackpackButton;

    @FindBy(className = "shopping_cart_link")
    WebElementFacade cartIcon;

    // ELEMENTOS CARRITO

    @FindBy(className = "inventory_item_name")
    WebElementFacade itemName;

    // ELEMENTOS CHECKOUT

    @FindBy(id = "checkout")
    WebElementFacade checkoutButton;

    @FindBy(id = "first-name")
    WebElementFacade firstNameField;

    @FindBy(id = "last-name")
    WebElementFacade lastNameField;

    @FindBy(id = "postal-code")
    WebElementFacade zipCodeField;

    @FindBy(id = "continue")
    WebElementFacade continueButton;

    @FindBy(id = "finish")
    WebElementFacade finishButton;

    @FindBy(className = "complete-header")
    WebElementFacade completeHeader;

    // MÉTODOS

    public void abrirUrl(String url) {
        getDriver().get(url);
    }

    public void enterUsername(String user) {
        username.waitUntilVisible().type(user);
    }

    public void enterPassword(String pass) {
        password.waitUntilVisible().type(pass);
    }

    public void clickLogin() {
        loginButton.waitUntilClickable().click();
    }

    public boolean estaEnProductos() {
        pageTitle.waitUntilVisible();
        return pageTitle.getText().equalsIgnoreCase("Products");
    }

    public boolean muestraErrorLogin() {
        loginError.waitUntilVisible();
        return loginError.isVisible();
    }

    public boolean obtenerUrlActual(String texto) {
        return getDriver().getCurrentUrl().contains(texto);
    }

    public void agregarBackpackAlCarrito() {
        addBackpackButton.waitUntilClickable().click();
    }

    public void abrirCarrito() {
        cartIcon.waitUntilClickable().click();
    }

    public boolean estaEnCarrito() {
        return getDriver().getCurrentUrl().contains("cart");
    }

    public boolean carritoTieneBackpack() {
        itemName.waitUntilVisible();
        return itemName.getText().contains("Sauce Labs Backpack");
    }

    public void irACheckout() { checkoutButton.click(); }

    public void completarDatos(String fName, String lName, String zip) {
        firstNameField.type(fName);
        lastNameField.type(lName);
        zipCodeField.type(zip);
    }

    public void clickEnContinue() { continueButton.click(); }
    public void clickEnFinish() { finishButton.click(); }

    public String obtenerMensajeConfirmacion() {
        return completeHeader.getText();
    }

    public String obtenerTextoError() {
        return loginError.waitUntilVisible().getText();
    }
}
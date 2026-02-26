package steps;

import net.serenitybdd.annotations.Step;
import page.SaucePage;

public class SauceSteps {

    SaucePage saucePage;

    @Step("Abrir la página de SauceDemo")
    public void abrirSauceDemo(String url) {
        saucePage.abrirUrl(url);
    }

    @Step("Ingresar usuario: {0}")
    public void ingresarUsuario(String username) {
        saucePage.enterUsername(username);
    }

    @Step("Ingresar contraseña")
    public void ingresarPassword(String password) {
        saucePage.enterPassword(password);
    }

    @Step("Hacer clic en Login")
    public void hacerClickLogin() {
        saucePage.clickLogin();
    }

    @Step("Validar que estoy en la página de productos")
    public boolean validarPaginaProductos() {
        return saucePage.estaEnProductos();
    }

    @Step("Validar que la URL contiene inventory")
    public boolean validarUrlInventario(String texto) {
        return saucePage.obtenerUrlActual(texto);
    }

    @Step("Validar mensaje de error de login")
    public boolean validarErrorLogin() {
        return saucePage.muestraErrorLogin();
    }

    @Step("Agregar Backpack al carrito")
    public void agregarBackpack() {
        saucePage.agregarBackpackAlCarrito();
    }

    @Step("Abrir carrito")
    public void abrirCarrito() {
        saucePage.abrirCarrito();
    }

    @Step("Validar que estoy en el carrito")
    public boolean validarCarrito() {
        return saucePage.estaEnCarrito();
    }

    @Step("Validar que el carrito contiene Backpack")
    public boolean validarBackpackEnCarrito() {
        return saucePage.carritoTieneBackpack();
    }

    @Step("Hacer clic en Checkout")
    public void clickCheckout() {
        saucePage.irACheckout();
    }

    @Step("Ingresar datos de envío: {0}, {1}, {2}")
    public void ingresarDatosEnvio(String nombre, String apellido, String zip) {
        saucePage.completarDatos(nombre, apellido, zip);
    }

    @Step("Hacer clic en Continuar")
    public void clickContinue() {
        saucePage.clickEnContinue();
    }

    @Step("Hacer clic en Finalizar")
    public void clickFinish() {
        saucePage.clickEnFinish();
    }

    @Step("Validar mensaje de éxito: {0}")
    public boolean validarMensajeExito(String mensajeEsperado) {
        return saucePage.obtenerMensajeConfirmacion().equalsIgnoreCase(mensajeEsperado);
    }


    @Step("Validar que el mensaje de error contiene: {0}")
    public boolean validarTextoError(String textoEsperado) {
        return saucePage.obtenerTextoError().contains(textoEsperado);
    }
}
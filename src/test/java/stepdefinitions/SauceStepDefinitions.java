package stepdefinitions;

import io.cucumber.java.es.*;
import net.serenitybdd.annotations.Steps;
import net.thucydides.model.util.EnvironmentVariables;
import org.junit.Assert;
import steps.SauceSteps;
import utils.TestConfig;

public class SauceStepDefinitions {

    @Steps
    SauceSteps sauceSteps;

    EnvironmentVariables environmentVariables;

    private TestConfig config() {
        return new TestConfig(environmentVariables);
    }

    @Dado("que el usuario abre la página de SauceDemo")
    public void abrirSauceDemo() {
        sauceSteps.abrirSauceDemo(config().baseUrl());
    }

    @Cuando("escribo el usuario válido")
    public void escriboUsuarioValido() {
        sauceSteps.ingresarUsuario(config().validUser());
    }

    @Y("escribo la contraseña válida")
    public void escriboPasswordValida() {
        sauceSteps.ingresarPassword(config().validPass());
    }

    @Cuando("escribo el usuario inválido")
    public void escriboUsuarioInvalido() {
        sauceSteps.ingresarUsuario(config().invalidUser());
    }

    @Y("escribo la contraseña inválida")
    public void escriboPasswordInvalida() {
        sauceSteps.ingresarPassword(config().invalidPass());
    }

    @Cuando("escribo el usuario vacío")
    public void escriboUsuarioVacio() {
        sauceSteps.ingresarUsuario(config().emptyUser());
    }

    @Y("escribo la contraseña vacía")
    public void escriboPasswordVacia() {
        sauceSteps.ingresarPassword(config().emptyPass());
    }

    @Y("hago clic en el boton Login")
    public void clickLogin() {
        sauceSteps.hacerClickLogin();
    }

    @Entonces("se muestra la pagina de productos")
    public void validaProductos() {
        Assert.assertTrue("No se mostró la página de productos",
                sauceSteps.validarPaginaProductos());
    }

    @Y("la URL contiene {string}")
    public void validaUrl(String texto) {
        Assert.assertTrue("La URL no contiene el texto esperado",
                sauceSteps.validarUrlInventario(texto));
    }

    @Entonces("se muestra un mensaje de error de login")
    public void validaErrorLogin() {
        Assert.assertTrue("No se mostró mensaje de error",
                sauceSteps.validarErrorLogin());
    }

    @Y("agrego el producto backpack al carrito")
    public void agregoBackpack() {
        sauceSteps.agregarBackpack();
    }

    @Y("abro el carrito")
    public void abroCarrito() {
        sauceSteps.abrirCarrito();
    }

    @Entonces("se muestra el carrito")
    public void validaCarrito() {
        Assert.assertTrue("No estoy en carrito",
                sauceSteps.validarCarrito());
    }

    @Y("el carrito contiene el producto backpack")
    public void validaBackpackCarrito() {
        Assert.assertTrue("El carrito no contiene Backpack",
                sauceSteps.validarBackpackEnCarrito());
    }

    @Cuando("escribo el usuario bloqueado")
    public void escriboUsuarioBloqueado() {
        sauceSteps.ingresarUsuario(config().lockedUser());
    }

    @Y("completo la informacion de envio con {string}, {string} y {string}")
    public void completoInformacion(String nombre, String apellido, String zip) {
        sauceSteps.ingresarDatosEnvio(nombre, apellido, zip);
    }

    @Entonces("se muestra el mensaje de confirmacion {string}")
    public void validaMensajeConfirmacion(String mensaje) {
        Assert.assertTrue("El mensaje de éxito no es el esperado",
                sauceSteps.validarMensajeExito(mensaje));
    }

    @Entonces("se muestra un mensaje de error que contiene {string}")
    public void validaTextoDeError(String texto) {
        Assert.assertTrue("El mensaje de error no contiene el texto esperado",
                sauceSteps.validarTextoError(texto));
    }

    @Y("hago clic en el boton Checkout")
    public void clickEnCheckout() {
        sauceSteps.clickCheckout();
    }

    @Y("hago clic en el boton Continue")
    public void clickEnContinue() {
        sauceSteps.clickContinue();
    }

    @Y("hago clic en el boton Finish")
    public void clickEnFinish() {
        sauceSteps.clickFinish();
    }
}
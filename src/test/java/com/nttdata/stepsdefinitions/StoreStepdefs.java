package com.nttdata.stepsdefinitions;

import com.nttdata.steps.StoreSteps;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StoreStepdefs {
    @Given("estoy en la página de la tienda")
    public void estoyEnLaPáginaDeLaTienda() {
        StoreSteps.abrirPagina();
    }

    @And("me logueo con mi correo {string} y clave {string}")
    public void meLogueoConMiUsuarioYClave(String email, String pass) {
        StoreSteps.login(email, pass);
    }

    @Then("valido la autenticacion {string}")
    public void validoLaAutenticacion(String resultado) {
        StoreSteps.validarLogin(resultado);
    }

    @When("navego a la categoria {string} y subcategoria {string}")
    public void navegoALaCategoriaYSubcategoria(String cat, String sub) {
        StoreSteps.navegarCategoria(cat, sub);
    }

    @And("agrego {int} unidades del primer producto al carrito")
    public void agregoUnidadesDelPrimerProductoAlCarrito(int cant) {
        StoreSteps.agregarProducto(cant);
    }

    @Then("valido en el popup la confirmación del producto agregado")
    public void validoEnElPopupLaConfirmaciónDelProductoAgregado() {
        StoreSteps.validarPopup();
    }

    @And("valido en el popup que el monto total sea calculado correctamente")
    public void validoEnElPopupQueElMontoTotalSeaCalculadoCorrectamente() {
        StoreSteps.validarMontoPopup();
    }

    @When("finalizo la compra")
    public void finalizoLaCompra() {
        StoreSteps.finalizarCompra();
    }

    @Then("valido el titulo de la pagina del carrito")
    public void validoElTituloDeLaPaginaDelCarrito() {
        StoreSteps.validarPaginaCarrito();
    }

    @And("vuelvo a validar el calculo de precios en el carrito")
    public void vuelvoAValidarElCalculoDePreciosEnElCarrito() {
        StoreSteps.validarCalculoCarrito();
    }
}

package com.nttdata.page;

import org.openqa.selenium.By;

public class StorePage {
    // LOGIN
    public static By aSingIn = By.xpath("//a[.//span[contains(text(),'Iniciar sesión')]]");
    public static By inputEmail = By.id("field-email");
    public static By inputPassword = By.id("field-password");
    public static By btnSubmitLogin = By.id("submit-login");
    public static By userName = By.xpath("//a[contains(@class,'account')]//span");

    // CATEGORÍAS
    public static By category(String cat) {
        return By.xpath("//ul[@id='top-menu']//a[@data-depth='0' and contains(.,'"+cat+"')]");
    }

    public static By subcategory(String cat, String sub) {
        return By.xpath("//ul[@id='top-menu']//li[a[contains(.,'"+cat+"')]]//a[@data-depth='1' and contains(.,'"+sub+"')]");
    }

    //PRODUCTOS
    public static By linkProduct = By.xpath("//h2[@class='h3 product-title']");
    public static By inputCant = By.id("quantity_wanted");
    public static By btnAddCar =By.xpath("//button[@data-button-action='add-to-cart']");
    //POPUP CARRITO
    public static By modalCarrito = By.xpath("//div[contains(@class,'modal-content')]//h4[contains(text(),'Producto añadido correctamente')]");
    public static By textCant = By.xpath("//span[contains(@class,'product-quantity')]/strong");
    public static By textUnitPrice = By.xpath("//p[contains(@class,'product-price')]");
    public static By textTotal = By.xpath("//p[contains(@class,'product-total')]//span[@class='value']");
    public static By btnFinalizarCompra = By.xpath("//div[@id='blockcart-modal']//a[contains(@class,'btn-primary')]");

    //PAGINA CARRITO
    public static By textCarritoTitulo = By.xpath("//h1[normalize-space()='Carrito']");
    public static By carritoCant = By.xpath("//input[contains(@class,'js-cart-line-product-quantity')]");
    public static By carritoUnitPrice = By.xpath("//div[contains(@class,'product-price')]//span[@class='price']");
    public static By carritoTotal = By.xpath("//div[contains(@class,'cart-total')]//span[@class='value']");




}

package com.nttdata.steps;

import com.nttdata.page.StorePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class StoreSteps {
    static WebDriver driver;
    static WebDriverWait wait;
    public static void abrirPagina() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get("https://qalab.bensg.com/store/es");
    }

    public static void login(String email, String pass) {
        wait.until(ExpectedConditions.elementToBeClickable(StorePage.aSingIn)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(StorePage.inputEmail)).sendKeys(email);
        driver.findElement(StorePage.inputPassword).sendKeys(pass);
        driver.findElement(StorePage.btnSubmitLogin).click();
    }

    public static void validarLogin(String resultado) {
        if (resultado.equals("OK")) {

            wait.until(ExpectedConditions.visibilityOfElementLocated(StorePage.userName));

            String texto = driver.findElement(StorePage.userName).getText();

            if (texto.isEmpty()) {
                throw new RuntimeException("Login fallido");
            }

        } else {

            boolean error = driver.getPageSource().contains("Authentication failed");

            if (!error) {
                throw new RuntimeException("Debía fallar el login");
            }
        }
    }

    public static void navegarCategoria(String cat, String sub) {
        try {
            // Hover en categoría
            WebElement categoria = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            StorePage.category(cat)
                    )
            );

            Actions actions = new Actions(driver);
            actions.moveToElement(categoria).perform();

            // Click en subcategoría
            WebElement subcategoria = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            StorePage.subcategory(cat,sub)
                    )
            );

            subcategoria.click();

        } catch (Exception e) {
            throw new RuntimeException("Categoría no encontrada: " + cat);
        }
    }

    public static void agregarProducto(int cant) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(StorePage.linkProduct));

        //driver.findElements(StorePage.linkProduct).get(0).click();
        driver.findElement(StorePage.linkProduct).click();

        // subir a 2 unidades
        WebElement inputCant = wait.until(ExpectedConditions.visibilityOfElementLocated(StorePage.inputCant));
        // Limpiar y escribir cantidad
        inputCant.click();
        inputCant.sendKeys(Keys.CONTROL + "a");
        inputCant.sendKeys(Keys.DELETE);
        inputCant.sendKeys(String.valueOf(cant));

        //validar si se escribio bien la cantidad
        String valor = inputCant.getAttribute("value");
        if (!valor.equals(String.valueOf(cant))) {
            throw new RuntimeException("No se pudo establecer la cantidad");
        }
        //agregar al carrito
        driver.findElement(StorePage.btnAddCar).click();
    }

    public static void validarPopup() {
        WebElement popup = wait.until(
                ExpectedConditions.visibilityOfElementLocated(StorePage.modalCarrito)
        );

        if (!popup.isDisplayed()) {
            throw new RuntimeException("El popup de producto agregado no apareció");
        }
    }

    public static void validarMontoPopup() {
        // Cantidad
        String cantidadTxt = wait.until(
                ExpectedConditions.visibilityOfElementLocated(StorePage.textCant)
        ).getText();

        int cantidad = Integer.parseInt(cantidadTxt);

        // Precio unitario (ej: "19,12 PEN")
        String precioTxt = driver.findElement(StorePage.textUnitPrice).getText()
                .replace("PEN", "")
                .replace(",", ".")
                .trim();

        double precio = Double.parseDouble(precioTxt);

        // Total (ej: "76,48 PEN")
        String totalTxt = driver.findElement(StorePage.textTotal).getText()
                .replace("PEN", "")
                .replace(",", ".")
                .trim();

        double total = Double.parseDouble(totalTxt);

        // Cálculo esperado
        double esperado = cantidad * precio;
        if (Math.abs(total - esperado) > 0.01) {
            throw new RuntimeException(
                    "Error en cálculo: esperado=" + esperado + " pero fue=" + total
            );
        }
    }

    public static void finalizarCompra() {
        wait.until(ExpectedConditions.elementToBeClickable(StorePage.btnFinalizarCompra)).click();
    }

    public static void validarPaginaCarrito() {
        WebElement titulo = wait.until(
                ExpectedConditions.visibilityOfElementLocated(StorePage.textCarritoTitulo)
        );

        String texto = titulo.getText().trim();

        if (!texto.equalsIgnoreCase("Carrito")) {
            throw new RuntimeException("No estás en carrito. Texto encontrado: " + texto);
        }
    }

    public static void validarCalculoCarrito() {
        // Cantidad (input)
        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(StorePage.carritoCant)
        );

        int cantidad = Integer.parseInt(input.getAttribute("value"));

        // Precio unitario
        String precioTxt = driver.findElement(StorePage.carritoUnitPrice).getText()
                .replace("PEN", "")
                .replace(",", ".")
                .trim();

        double precio = Double.parseDouble(precioTxt);

        // Total general
        String totalGeneralTxt = driver.findElement(StorePage.carritoTotal).getText()
                .replace("PEN", "")
                .replace(",", ".")
                .trim();

        double totalGeneral = Double.parseDouble(totalGeneralTxt);

        // Cálculo esperado
        double esperado = cantidad * precio;


        // Validación total carrito
        if (Math.abs(totalGeneral - esperado) > 0.01) {
            throw new RuntimeException(
                    "Error total carrito: esperado=" + esperado + " pero fue=" + totalGeneral
            );
        }
    }
}

package com.demoblaze.tasks;

import com.demoblaze.userinterfaces.CarritoPage;
import com.demoblaze.userinterfaces.FormularioPagoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

/**
 * Task: Completar el formulario de compra con información de pago.
 * Patrón fluent: conDatos().nombre(v).pais(v).ciudad(v).numeroTarjeta(v).mes(v).anio(v)
 *
 * Flujo:
 * 1. Hace clic en "Place Order" en el carrito.
 * 2. Espera a que aparezca el modal del formulario.
 * 3. Llena todos los campos con los datos proporcionados.
 * 4. Hace clic en "Purchase".
 */
public class CompletarFormularioDeCompraTask implements Task {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(CompletarFormularioDeCompraTask.class);

    private String nombre;
    private String pais;
    private String ciudad;
    private String numeroTarjeta;
    private String mes;
    private String anio;

    public CompletarFormularioDeCompraTask() {}

    public static CompletarFormularioDeCompraTask conDatos() {
        return Tasks.instrumented(CompletarFormularioDeCompraTask.class);
    }

    public CompletarFormularioDeCompraTask nombre(String nombre) {
        this.nombre = nombre;
        return this;
    }

    public CompletarFormularioDeCompraTask pais(String pais) {
        this.pais = pais;
        return this;
    }

    public CompletarFormularioDeCompraTask ciudad(String ciudad) {
        this.ciudad = ciudad;
        return this;
    }

    public CompletarFormularioDeCompraTask numeroTarjeta(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
        return this;
    }

    public CompletarFormularioDeCompraTask mes(String mes) {
        this.mes = mes;
        return this;
    }

    public CompletarFormularioDeCompraTask anio(String anio) {
        this.anio = anio;
        return this;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        WebDriverWait espera = new WebDriverWait(driver, Duration.ofSeconds(10));

        LOGGER.info("Haciendo clic en 'Place Order'");
        espera.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(text(), 'Place Order')]")));
        actor.attemptsTo(Click.on(CarritoPage.BTN_REALIZAR_PEDIDO));

        LOGGER.info("Esperando que aparezca el modal del formulario de pago");
        espera.until(ExpectedConditions.visibilityOfElementLocated(By.id("orderModal")));

        LOGGER.info("Llenando datos del formulario: nombre={}, pais={}, ciudad={}", nombre, pais, ciudad);
        actor.attemptsTo(
                Enter.theValue(nombre).into(FormularioPagoPage.INP_NOMBRE),
                Enter.theValue(pais).into(FormularioPagoPage.INP_PAIS),
                Enter.theValue(ciudad).into(FormularioPagoPage.INP_CIUDAD),
                Enter.theValue(numeroTarjeta).into(FormularioPagoPage.INP_NUMERO_TARJETA),
                Enter.theValue(mes).into(FormularioPagoPage.INP_MES),
                Enter.theValue(anio).into(FormularioPagoPage.INP_ANIO)
        );

        LOGGER.info("Haciendo clic en 'Purchase'");
        espera.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(text(), 'Purchase')]")));
        actor.attemptsTo(Click.on(FormularioPagoPage.BTN_COMPRAR));
    }
}

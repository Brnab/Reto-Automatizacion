package com.demoblaze.tasks;

import com.demoblaze.userinterfaces.CatalogoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

/**
 * Task: Seleccionar y agregar dos productos al carrito de compras.
 * Navega al catálogo → selecciona producto1 → agrega al carrito → acepta alerta
 * → vuelve al catálogo → selecciona producto2 → agrega al carrito → acepta alerta.
 */
public class SeleccionarYAgregarProductosAlCarritoTask implements Task {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(SeleccionarYAgregarProductosAlCarritoTask.class);
    private static final String URL_PRINCIPAL = "https://www.demoblaze.com/";

    private final String producto1;
    private final String producto2;

    public SeleccionarYAgregarProductosAlCarritoTask(String producto1, String producto2) {
        this.producto1 = producto1;
        this.producto2 = producto2;
    }

    public static SeleccionarYAgregarProductosAlCarritoTask productos(String producto1, String producto2) {
        return Tasks.instrumented(SeleccionarYAgregarProductosAlCarritoTask.class, producto1, producto2);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        WebDriverWait espera = new WebDriverWait(driver, Duration.ofSeconds(15));

        LOGGER.info("Agregando primer producto al carrito: {}", producto1);
        actor.attemptsTo(Open.url(URL_PRINCIPAL));
        espera.until(ExpectedConditions.presenceOfElementLocated(By.id("tbodyid")));
        espera.until(ExpectedConditions.elementToBeClickable(By.linkText(producto1)));
        actor.attemptsTo(Click.on(CatalogoPage.lnkProducto(producto1)));
        espera.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(), 'Add to cart')]")));
        actor.attemptsTo(Click.on(CatalogoPage.BTN_AGREGAR_CARRITO));
        espera.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();

        LOGGER.info("Agregando segundo producto al carrito: {}", producto2);
        actor.attemptsTo(Open.url(URL_PRINCIPAL));
        espera.until(ExpectedConditions.presenceOfElementLocated(By.id("tbodyid")));
        espera.until(ExpectedConditions.elementToBeClickable(By.linkText(producto2)));
        actor.attemptsTo(Click.on(CatalogoPage.lnkProducto(producto2)));
        espera.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(), 'Add to cart')]")));
        actor.attemptsTo(Click.on(CatalogoPage.BTN_AGREGAR_CARRITO));
        espera.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();

        LOGGER.info("Dos productos agregados al carrito exitosamente");
    }
}

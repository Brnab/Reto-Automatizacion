package com.demoblaze.tasks;

import com.demoblaze.userinterfaces.CatalogoPage;
import com.demoblaze.userinterfaces.CarritoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

/**
 * Task: Navegar al carrito y verificar que los productos estén visibles.
 * Hace clic en el enlace del carrito y espera a que cargue la tabla de productos.
 */
public class VisualizarCarritoDeComprasTask implements Task {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(VisualizarCarritoDeComprasTask.class);

    public VisualizarCarritoDeComprasTask() {}

    public static VisualizarCarritoDeComprasTask paraVerificar() {
        return Tasks.instrumented(VisualizarCarritoDeComprasTask.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        WebDriverWait espera = new WebDriverWait(driver, Duration.ofSeconds(10));

        LOGGER.info("Navegando al carrito de compras");
        actor.attemptsTo(Click.on(CatalogoPage.BTN_CARRITO));

        LOGGER.info("Esperando que cargue la tabla del carrito");
        espera.until(ExpectedConditions.presenceOfElementLocated(By.id("tbodyid")));
        espera.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.xpath("//tbody[@id='tbodyid']/tr")));

        LOGGER.info("Carrito cargado con productos visibles");
    }
}

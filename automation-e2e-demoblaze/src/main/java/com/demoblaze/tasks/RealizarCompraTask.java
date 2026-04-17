package com.demoblaze.tasks;

import com.demoblaze.userinterfaces.ConfirmacionDeCompraPage;
import com.demoblaze.userinterfaces.FormularioPagoPage;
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
 * Task: Realizar la compra haciendo clic en "Purchase" y esperar confirmación.
 * Espera el botón Purchase, lo presiona y verifica que aparezca el modal de confirmación.
 */
public class RealizarCompraTask implements Task {

    private static final Logger LOGGER = LoggerFactory.getLogger(RealizarCompraTask.class);

    public RealizarCompraTask() {}

    public static RealizarCompraTask ahora() {
        return Tasks.instrumented(RealizarCompraTask.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        WebDriverWait espera = new WebDriverWait(driver, Duration.ofSeconds(10));

        LOGGER.info("Haciendo clic en botón Comprar (Purchase)");
        espera.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(text(), 'Purchase')]")));
        actor.attemptsTo(Click.on(FormularioPagoPage.BTN_COMPRAR));

        LOGGER.info("Esperando modal de confirmación de compra");
        espera.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[contains(text(), 'Thank you for your purchase!')]")));
        LOGGER.info("Compra procesada - modal de confirmación visible");
    }
}

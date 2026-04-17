package com.demoblaze.tasks;

import com.demoblaze.userinterfaces.CatalogoPage;
import com.demoblaze.userinterfaces.ConfirmacionDeCompraPage;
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
 * Task: Cerrar el modal de confirmación de compra haciendo clic en "OK".
 * Espera a que el modal se cierre y la página principal vuelva a ser visible.
 */
public class CerrarModalDeConfirmacionTask implements Task {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(CerrarModalDeConfirmacionTask.class);

    public CerrarModalDeConfirmacionTask() {}

    public static CerrarModalDeConfirmacionTask haciendoClicEnAceptar() {
        return Tasks.instrumented(CerrarModalDeConfirmacionTask.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        WebDriverWait espera = new WebDriverWait(driver, Duration.ofSeconds(10));

        LOGGER.info("Cerrando modal de confirmación");
        actor.attemptsTo(Click.on(ConfirmacionDeCompraPage.BTN_ACEPTAR));

        LOGGER.info("Esperando que el modal se cierre");
        espera.until(ExpectedConditions.invisibilityOfElementLocated(By.id("orderModal")));

        espera.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//a[contains(text(), 'Phones')]")));
        LOGGER.info("Modal cerrado - página principal visible");
    }
}

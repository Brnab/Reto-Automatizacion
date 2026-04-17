package com.demoblaze.tasks;

import com.demoblaze.userinterfaces.ConfirmacionDeCompraPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

/**
 * Task: Confirmar la compra verificando que el modal de confirmación sea visible.
 * Espera el mensaje "Thank you for your purchase!" y el botón OK.
 */
public class ConfirmarCompraTask implements Task {

    private static final Logger LOGGER = LoggerFactory.getLogger(ConfirmarCompraTask.class);

    public ConfirmarCompraTask() {}

    public static ConfirmarCompraTask accion() {
        return Tasks.instrumented(ConfirmarCompraTask.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        WebDriverWait espera = new WebDriverWait(driver, Duration.ofSeconds(10));

        LOGGER.info("Esperando modal de confirmación de compra");
        espera.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[contains(text(), 'Thank you for your purchase!')]")));

        espera.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[contains(text(), 'OK')]")));

        LOGGER.info("Modal de confirmación visible con mensaje y botón OK");
    }
}

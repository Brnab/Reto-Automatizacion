package com.demoblaze.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Question: Verifica si el mensaje de confirmación de compra está visible.
 * Retorna true si el modal con "Thank you for your purchase!" es visible.
 */
public class ValidarMensajeDeConfirmacion {

    private static final By TEXTO_CONFIRMACION =
            By.xpath("//h2[contains(text(), 'Thank you for your purchase!')]");

    private ValidarMensajeDeConfirmacion() {}

    public static Question<Boolean> estaVisible() {
        return actor -> {
            try {
                WebDriver driver = BrowseTheWeb.as(actor).getDriver();
                new WebDriverWait(driver, Duration.ofSeconds(15))
                        .until(ExpectedConditions.visibilityOfElementLocated(TEXTO_CONFIRMACION));
                return true;
            } catch (Exception e) {
                return false;
            }
        };
    }

    public static Question<String> texto() {
        return actor -> {
            try {
                WebDriver driver = BrowseTheWeb.as(actor).getDriver();
                new WebDriverWait(driver, Duration.ofSeconds(10))
                        .until(ExpectedConditions.visibilityOfElementLocated(TEXTO_CONFIRMACION));
                return driver.findElement(TEXTO_CONFIRMACION).getText();
            } catch (Exception e) {
                return "";
            }
        };
    }
}

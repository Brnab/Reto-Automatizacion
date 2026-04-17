package com.demoblaze.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * UserInterface: Modal de Confirmación de Compra de DemoBlaze.
 * Centraliza locators del modal de confirmación usando Target con prefijos GNP.
 */
public class ConfirmacionDeCompraPage {

    public static final Target SEC_MODAL_CONFIRMACION =
            Target.the("Modal de confirmación de compra").located(By.id("orderModal"));

    public static final Target TXT_MENSAJE_CONFIRMACION =
            Target.the("Mensaje de confirmación de compra").located(
                    By.xpath("//h2[contains(text(), 'Thank you for your purchase!')]"));

    public static final Target TXT_DETALLES_CONFIRMACION =
            Target.the("Detalles de la confirmación").located(
                    By.xpath("//div[@id='orderModal']//p"));

    public static final Target BTN_ACEPTAR =
            Target.the("Botón aceptar confirmación (OK)").located(
                    By.xpath("//button[contains(text(), 'OK')]"));
}

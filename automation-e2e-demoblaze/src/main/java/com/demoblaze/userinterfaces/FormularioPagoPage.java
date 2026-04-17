package com.demoblaze.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * UserInterface: Modal de Formulario de Pago de DemoBlaze.
 * Centraliza locators del formulario de compra usando Target con prefijos GNP.
 */
public class FormularioPagoPage {

    public static final Target SEC_MODAL_COMPRA =
            Target.the("Modal formulario de compra").located(By.id("orderModal"));

    public static final Target INP_NOMBRE =
            Target.the("Campo nombre del comprador").located(By.id("name"));

    public static final Target INP_PAIS =
            Target.the("Campo país del comprador").located(By.id("country"));

    public static final Target INP_CIUDAD =
            Target.the("Campo ciudad del comprador").located(By.id("city"));

    public static final Target INP_NUMERO_TARJETA =
            Target.the("Campo número de tarjeta").located(By.id("card"));

    public static final Target INP_MES =
            Target.the("Campo mes de expiración").located(By.id("month"));

    public static final Target INP_ANIO =
            Target.the("Campo año de expiración").located(By.id("year"));

    public static final Target BTN_CERRAR =
            Target.the("Botón cerrar formulario").located(By.xpath("//div[@id='orderModal']//button[@class='close']"));

    public static final Target BTN_COMPRAR =
            Target.the("Botón comprar (Purchase)").located(By.xpath("//button[contains(text(), 'Purchase')]"));
}

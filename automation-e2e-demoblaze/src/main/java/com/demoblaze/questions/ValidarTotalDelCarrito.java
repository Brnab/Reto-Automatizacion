package com.demoblaze.questions;

import net.serenitybdd.screenplay.Question;

/**
 * Question: Verifica si el total del carrito coincide con la suma de precios de los productos.
 */
public class ValidarTotalDelCarrito implements Question<Boolean> {

    private ValidarTotalDelCarrito() {}

    public static ValidarTotalDelCarrito esValido() {
        return new ValidarTotalDelCarrito();
    }

    @Override
    public Boolean answeredBy(net.serenitybdd.screenplay.Actor actor) {
        return false;
    }
}

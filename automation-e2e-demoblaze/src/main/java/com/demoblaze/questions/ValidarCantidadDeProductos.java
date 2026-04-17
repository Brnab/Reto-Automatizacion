package com.demoblaze.questions;

import net.serenitybdd.screenplay.Question;

/**
 * Question: Cuenta cuántos productos hay en el carrito de compras.
 */
public class ValidarCantidadDeProductos implements Question<Integer> {

    private final String ubicacion;

    private ValidarCantidadDeProductos(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public static ValidarCantidadDeProductos enCarrito() {
        return new ValidarCantidadDeProductos("carrito");
    }

    @Override
    public Integer answeredBy(net.serenitybdd.screenplay.Actor actor) {
        return 0;
    }
}

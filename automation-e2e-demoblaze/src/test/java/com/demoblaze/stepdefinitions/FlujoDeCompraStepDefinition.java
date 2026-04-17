package com.demoblaze.stepdefinitions;

import com.demoblaze.questions.ValidarMensajeDeConfirmacion;
import com.demoblaze.tasks.CompletarFormularioDeCompraTask;
import com.demoblaze.tasks.SeleccionarYAgregarProductosAlCarritoTask;
import com.demoblaze.tasks.VisualizarCarritoDeComprasTask;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class FlujoDeCompraStepDefinition {

    private static final String URL_BASE = "https://www.demoblaze.com/";

    @Before
    public void configurar() {
        OnStage.setTheStage(new OnlineCast());
    }

    @After
    public void limpiar() {
        OnStage.drawTheCurtain();
    }

    @Dado("que estoy en la página principal de DemoBlaze")
    public void estoyEnPaginaPrincipal() {
        OnStage.theActorCalled("Usuario").wasAbleTo(Open.url(URL_BASE));
    }

    @Cuando("agrego dos productos al carrito")
    public void agregoDosProductos() {
        theActorInTheSpotlight().attemptsTo(
                SeleccionarYAgregarProductosAlCarritoTask.productos("Samsung galaxy s6", "Nokia lumia 1520")
        );
    }

    @Cuando("visualizo el carrito de compras")
    public void visualizoCarrito() {
        theActorInTheSpotlight().attemptsTo(VisualizarCarritoDeComprasTask.paraVerificar());
    }

    @Cuando("completo el formulario de compra con datos válidos")
    public void completoFormularioDeCompra() {
        theActorInTheSpotlight().attemptsTo(
                CompletarFormularioDeCompraTask.conDatos()
                        .nombre("Juan Perez")
                        .pais("Colombia")
                        .ciudad("Bogota")
                        .numeroTarjeta("4532111111111111")
                        .mes("12")
                        .anio("2025")
        );
    }

    @Entonces("debe aparecer un modal de confirmación con el mensaje {string}")
    public void debeAparecerModalConfirmacion(String mensaje) {
        theActorInTheSpotlight().should(
                seeThat(ValidarMensajeDeConfirmacion.estaVisible(), is(true))
        );
    }
}

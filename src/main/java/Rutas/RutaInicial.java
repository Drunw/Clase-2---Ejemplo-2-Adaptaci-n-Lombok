package Rutas;
import Modelo.Usuario;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.dataformat.JsonLibrary;

public class RutaInicial extends RouteBuilder {

    @Override
    public void configure() throws Exception {

        from("direct:entradaAdaptacion")
                .log("Entro una peticion: ${body}")
                .unmarshal().json(JsonLibrary.Jackson, Usuario.class)
                .log("Usuario adaptado: ${body}")
                .end();

    }
}


package dev.lucaslopes;

import java.util.logging.Logger;
import dev.lucaslopes.veiculo.Veiculo;

public class Intro {

    private static final Logger log = Logger.getLogger(Intro.class.getName());

    public static void main(String[] args) {
        var veiculo = Veiculo.newBuilder().setId(1).setAno(2016).setModelo("HB20").setMarca("Hyundai").build();
        log.info("Veiculo: " + veiculo.toString());
    }
}

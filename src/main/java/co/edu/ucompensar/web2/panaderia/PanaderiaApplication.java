package co.edu.ucompensar.web2.panaderia;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada de la Panaderia Virtual.
 *
 * Contexto del ejercicio (Semana 3 - Momento Evaluativo 1):
 * "Calidad en la Panaderia Virtual" - Pruebas independientes, configuracion
 * del proyecto y TDD con JUnit 5 y Mockito.
 */
@SpringBootApplication
public class PanaderiaApplication {

    public static void main(String[] args) {
        SpringApplication.run(PanaderiaApplication.class, args);
    }
}

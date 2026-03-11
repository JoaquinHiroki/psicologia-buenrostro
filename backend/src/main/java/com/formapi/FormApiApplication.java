package com.formapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicacion.
 *
 * Desde aqui arranca Spring Boot.
 * Tambien es el punto de entrada del backend.
 *
 * @author University Student
 * @version 1.0
 */
@SpringBootApplication
public class FormApiApplication {

    /**
     * Metodo main que inicia la aplicacion.
     */
    public static void main(String[] args) {
        SpringApplication.run(FormApiApplication.class, args);
        System.out.println("===================================");
        System.out.println("Form API Backend is running!");
        System.out.println("Server: http://localhost:8080");
        System.out.println("===================================");
    }
}

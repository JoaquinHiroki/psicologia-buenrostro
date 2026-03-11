package com.formapi.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * CorsConfig - Configuración de CORS
 *
 * Esta clase se encarga de habilitar CORS (Cross-Origin Resource Sharing)
 * en la aplicación. Básicamente permite que un frontend que está corriendo
 * en otro origen (por ejemplo un React en localhost:3000) pueda comunicarse
 * con este backend que corre en localhost:8080.
 *
 * Si no configuramos CORS, el navegador bloquearía estas peticiones por
 * razones de seguridad, ya que por defecto no se permiten solicitudes
 * entre diferentes orígenes.
 *
 * La anotación @Configuration indica que esta clase contiene configuraciones
 * que Spring debe cargar al iniciar la aplicación.
 *
 * @author University Student
 * @version 1.0
 */
@Configuration
public class CorsConfig {

    /**
     * Método que define cómo se manejarán las peticiones CORS en el proyecto.
     *
     * Aquí creamos un bean de tipo WebMvcConfigurer que nos permite
     * personalizar la configuración de Spring MVC.
     *
     * En este caso permitimos que el frontend pueda hacer solicitudes
     * al backend sin que el navegador las bloquee.
     *
     * Configuración aplicada:
     * - Origen permitido: http://localhost:3000 (donde corre el frontend en React)
     * - Métodos HTTP permitidos: GET, POST, PUT, DELETE y OPTIONS
     * - Headers permitidos: todos
     * - Credenciales habilitadas: permite enviar cookies o headers de autenticación
     *
     * @return configuración de CORS para toda la aplicación
     */
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {

            /**
             * Este método registra las reglas de CORS para los endpoints
             * del backend.
             */
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**") // aplica la configuración a todas las rutas del API
                        .allowedOrigins("http://localhost:3000", "http://localhost:5173") // permite peticiones desde el frontend
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // métodos HTTP permitidos
                        .allowedHeaders("*") // permite cualquier tipo de header
                        .allowCredentials(true); // permite enviar cookies o tokens de autenticación
            }
        };
    }
}
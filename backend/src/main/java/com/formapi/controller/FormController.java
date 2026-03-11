package com.formapi.controller;

import com.formapi.model.FormRequest;
import com.formapi.model.FormResponse;
import com.formapi.model.SubmissionRecord;
import com.formapi.services.FormService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * FormController - Controlador de la API
 *
 * Esta clase recibe las peticiones HTTP,
 * llama al servicio y devuelve la respuesta.
 *
 * @author University Student
 * @version 1.0
 */
@RestController
@RequestMapping("/api/form")
public class FormController {

    // Servicio principal del formulario
    private final FormService formService;

    /**
     * Constructor del controlador.
     */
    public FormController(FormService formService) {
        this.formService = formService;
    }

    /**
     * Recibe el formulario enviado por el frontend.
     * Si es valido, lo procesa.
     * Si no es valido, devuelve error 400.
     */
    @PostMapping("/submit")
    public ResponseEntity<FormResponse> submitForm(@RequestBody FormRequest request) {
        
        // Muestra en consola lo que llego
        System.out.println("Received form submission: " + request);

        // Primero valida los datos
        boolean isValid = formService.validateFormRequest(request);

        // Si algo esta mal, devuelve error
        if (!isValid) {
            FormResponse errorResponse = formService.createValidationErrorResponse();
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(errorResponse);
        }

        // Si todo esta bien, procesa y guarda el formulario
        FormResponse successResponse = formService.processFormData(request);

        // Devuelve la respuesta exitosa
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(successResponse);
    }

    /**
     * Devuelve todos los formularios guardados.
     */
    @GetMapping("/submissions")
    public ResponseEntity<List<SubmissionRecord>> getAllSubmissions() {
        List<SubmissionRecord> all = formService.getAllSubmissions();
        return ResponseEntity.ok(all);
    }

    /**
     * Devuelve cuántos formularios hay guardados.
     */
    @GetMapping("/submissions/count")
    public ResponseEntity<String> getSubmissionCount() {
        int count = formService.getSubmissionCount();
        return ResponseEntity.ok("Total submissions stored: " + count);
    }

    /**
     * Endpoint simple para saber si la API esta activa.
     */
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Form API is running successfully on port 8080!");
    }

    @GetMapping("/")
    public String home() {
        return "Backend Form API funcionando correctamente";
    }
}

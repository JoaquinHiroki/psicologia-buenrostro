package com.formapi.services;

import com.formapi.model.FormRequest;
import com.formapi.model.FormResponse;
import com.formapi.model.SubmissionRecord;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * FormService - Capa de servicio
 *
 * Aqui esta la logica principal del backend.
 * Esta clase valida los datos, genera informacion nueva,
 * guarda el registro en memoria y arma la respuesta.
 *
 * @author University Student
 * @version 2.0
 */
@Service
public class FormService {

    // Esta lista funciona como una base de datos en memoria.
    // Aqui se guardan todos los formularios validos.
    private final List<SubmissionRecord> submissions = Collections.synchronizedList(new ArrayList<>());

    /**
     * Revisa que todos los campos tengan informacion.
     * Si falta algo, el formulario no se procesa.
     */
    public boolean validateFormRequest(FormRequest request) {
        if (request == null) {
            return false;
        }

        // Cada campo debe existir y no venir vacio
        if (request.getNombre() == null || request.getNombre().trim().isEmpty()) {
            return false;
        }
        if (request.getEmail() == null || request.getEmail().trim().isEmpty()) {
            return false;
        }
        if (request.getTelefono() == null || request.getTelefono().trim().isEmpty()) {
            return false;
        }
        if (request.getAsunto() == null || request.getAsunto().trim().isEmpty()) {
            return false;
        }
        if (request.getMensaje() == null || request.getMensaje().trim().isEmpty()) {
            return false;
        }

        return true;
    }

    /**
     * Procesa un formulario valido.
     *
     * Aqui el sistema genera un ID, una fecha,
     * crea el registro, lo guarda en memoria
     * y devuelve una respuesta de exito.
     */
    public FormResponse processFormData(FormRequest request) {
        // Genera un ID corto para identificar el registro
        String registrationId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        // Guarda la fecha y hora en que se proceso el formulario
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        // Calcula el numero consecutivo del envio
        int submissionNumber = submissions.size() + 1;

        // Crea el registro completo y lo guarda en memoria
        SubmissionRecord record = new SubmissionRecord(registrationId, timestamp, submissionNumber, request);
        submissions.add(record);

        // Arma el mensaje de respuesta para el frontend
        String message = String.format(
            "¡Gracias %s! Tu solicitud fue registrada con el ticket #%s.",
            request.getNombre(), registrationId
        );

        String processedData = String.format(
            "Registro #%s | Folio: %d | Fecha: %s | De: %s (%s) | Asunto: %s | Total registros en sistema: %d",
            registrationId, submissionNumber, timestamp,
            request.getNombre(), request.getEmail(),
            request.getAsunto(), submissions.size()
        );

        return new FormResponse(true, message, processedData);
    }

    /**
     * Devuelve la respuesta de error cuando la validacion falla.
     */
    public FormResponse createValidationErrorResponse() {
        return new FormResponse(
            false,
            "Error: Todos los campos son obligatorios. Por favor, completa el formulario.",
            "Validation failed: One or more required fields are missing or empty."
        );
    }

    /**
     * Devuelve todos los formularios guardados en memoria.
     * Sirve para pruebas y para ver los registros acumulados.
     */
    public List<SubmissionRecord> getAllSubmissions() {
        return Collections.unmodifiableList(submissions);
    }

    /**
     * Devuelve cuántos formularios hay guardados.
     */
    public int getSubmissionCount() {
        return submissions.size();
    }
}

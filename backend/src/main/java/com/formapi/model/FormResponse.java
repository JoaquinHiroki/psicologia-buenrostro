package com.formapi.model;

/**
 * Modelo de salida del formulario.
 *
 * Esta clase representa la respuesta que vuelve al frontend.
 * Indica si todo salio bien y manda informacion del proceso.
 *
 * @author University Student
 * @version 1.0
 */
public class FormResponse {

    // Indica si el proceso fue exitoso
    private boolean success;
    
    // Mensaje principal para el usuario
    private String message;
    
    // Resumen de lo que hizo el backend
    private String processedData;

    /**
     * Constructor vacio.
     */
    public FormResponse() {
    }

    /**
     * Constructor con todos los campos.
     */
    public FormResponse(boolean success, String message, String processedData) {
        this.success = success;
        this.message = message;
        this.processedData = processedData;
    }

    // Metodos get y set

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getProcessedData() {
        return processedData;
    }

    public void setProcessedData(String processedData) {
        this.processedData = processedData;
    }

    @Override
    public String toString() {
        return "FormResponse{" +
                "success=" + success +
                ", message='" + message + '\'' +
                ", processedData='" + processedData + '\'' +
                '}';
    }
}

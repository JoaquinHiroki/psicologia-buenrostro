package com.formapi.model;

/**
 * SubmissionRecord - Registro guardado del formulario
 *
 * Este objeto representa un formulario ya procesado.
 * Guarda los datos del usuario junto con el ID,
 * la fecha y el numero de envio.
 */
public class SubmissionRecord {

    // ID generado por el servidor
    private String registrationId;

    // Fecha y hora del registro
    private String timestamp;

    // Numero consecutivo del envio
    private int submissionNumber;

    // Datos originales del formulario
    private FormRequest formData;

    public SubmissionRecord() {
    }

    public SubmissionRecord(String registrationId, String timestamp, int submissionNumber, FormRequest formData) {
        this.registrationId = registrationId;
        this.timestamp = timestamp;
        this.submissionNumber = submissionNumber;
        this.formData = formData;
    }

    // Metodos get y set

    public String getRegistrationId() {
        return registrationId;
    }

    public void setRegistrationId(String registrationId) {
        this.registrationId = registrationId;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public int getSubmissionNumber() {
        return submissionNumber;
    }

    public void setSubmissionNumber(int submissionNumber) {
        this.submissionNumber = submissionNumber;
    }

    public FormRequest getFormData() {
        return formData;
    }

    public void setFormData(FormRequest formData) {
        this.formData = formData;
    }

    @Override
    public String toString() {
        return "SubmissionRecord{" +
                "registrationId='" + registrationId + '\'' +
                ", timestamp='" + timestamp + '\'' +
                ", submissionNumber=" + submissionNumber +
                ", formData=" + formData +
                '}';
    }
}

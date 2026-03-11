    package com.formapi.model;

    /**
     * Modelo de entrada del formulario.
     *
     * Aqui se guardan los datos que manda el frontend.
     * Spring usa esta clase para convertir el JSON en un objeto Java.
     *
     * @author University Student
     * @version 1.0
     */
    public class FormRequest {

        // Nombre del usuario
        private String nombre;
        
        // Correo del usuario
        private String email;
        
        // Telefono del usuario
        private String telefono;
        
        // Asunto del mensaje
        private String asunto;
        
        // Contenido del mensaje
        private String mensaje;

        /**
         * Constructor vacio.
         */
        public FormRequest() {
        }

        /**
         * Constructor con todos los campos.
         */
        public FormRequest(String nombre, String email, String telefono, String asunto, String mensaje) {
            this.nombre = nombre;
            this.email = email;
            this.telefono = telefono;
            this.asunto = asunto;
            this.mensaje = mensaje;
        }

        // Metodos get y set

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getTelefono() {
            return telefono;
        }

        public void setTelefono(String telefono) {
            this.telefono = telefono;
        }

        public String getAsunto() {
            return asunto;
        }

        public void setAsunto(String asunto) {
            this.asunto = asunto;
        }

        public String getMensaje() {
            return mensaje;
        }

        public void setMensaje(String mensaje) {
            this.mensaje = mensaje;
        }

        @Override
        public String toString() {
            return "FormRequest{" +
                    "nombre='" + nombre + '\'' +
                    ", email='" + email + '\'' +
                    ", telefono='" + telefono + '\'' +
                    ", asunto='" + asunto + '\'' +
                    ", mensaje='" + mensaje + '\'' +
                    '}';
        }
    }

# Dr. Juan Pablo Buenrostro — Psicólogo Clínico

Aplicación web de contacto para consultorio psicológico.


## Descripción

Formulario de contacto donde los pacientes pueden enviar
su nombre, correo, teléfono, asunto y mensaje.
El backend valida los datos y regresa una respuesta en JSON.


## Estructura del proyecto

psicologia-buenrostro/
├── backend/   → Spring Boot REST API (Java 17)
└── frontend/  → React + Vite


## Cómo ejecutar el Backend

Requisitos: Java 17+, Maven 3.6+

cd backend
mvn clean install
mvn spring-boot:run

El servidor corre en: http://localhost:8080

Endpoints:
- POST /api/form/submit  → Enviar formulario
- GET  /api/form/health  → Verificar estado


## Cómo ejecutar el Frontend

Requisitos: Node.js

cd frontend
npm install
npm run dev

La app corre en: http://localhost:5173

> El backend debe estar corriendo antes de usar el formulario.

# Backend Form API

API REST desarrollada con Spring Boot para recibir formularios desde un frontend en React, validarlos, procesarlos y registrar los envios en memoria. El proyecto mantiene una arquitectura por capas y simula un flujo real de backend sin usar base de datos.

## Descripcion general

Cuando el usuario envia el formulario desde el frontend, el backend:

1. Recibe el JSON por HTTP.
2. Valida que todos los campos obligatorios tengan valor.
3. Genera un ID de registro unico.
4. Genera la fecha y hora del envio.
5. Guarda la informacion en memoria.
6. Devuelve una respuesta JSON con el resultado del proceso.

La aplicacion es ideal para practicas academicas porque muestra claramente la separacion entre controller, service, model y config, pero sin agregar complejidad innecesaria como base de datos, seguridad o JPA.

## Caracteristicas

- API REST con Spring Boot 3.2.3
- Java 17
- Arquitectura por capas
- Validacion manual de datos
- Registro de formularios en memoria
- Generacion de ticket de registro y timestamp
- Endpoints para consultar envios almacenados
- Configuracion CORS para frontend en React
- Respuestas JSON claras y faciles de probar

## Tecnologias

- Java 17
- Spring Boot 3.2.3
- Spring Web
- Maven
- Jackson

## Estructura del proyecto

```text
demo/
├── pom.xml
├── mvnw
├── mvnw.cmd
├── README.md
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── formapi/
        │           ├── FormApiApplication.java
        │           ├── config/
        │           │   └── CorsConfig.java
        │           ├── controller/
        │           │   └── FormController.java
        │           ├── model/
        │           │   ├── FormRequest.java
        │           │   ├── FormResponse.java
        │           │   └── SubmissionRecord.java
        │           └── services/
        │               └── FormService.java
        └── resources/
            └── application.properties
```

## Arquitectura

### `FormApiApplication`
Punto de entrada del proyecto. Inicia Spring Boot y levanta el servidor embebido en el puerto `8080`.

### `FormController`
Recibe las peticiones HTTP, llama a la capa de servicio y devuelve respuestas JSON o texto simple.

### `FormService`
Contiene la logica de negocio real del proyecto:

- valida campos obligatorios
- genera ID de registro
- genera timestamp
- calcula numero consecutivo
- guarda formularios en memoria
- construye la respuesta final

### `FormRequest`
Modelo de entrada. Representa el JSON que envia el frontend.

### `FormResponse`
Modelo de salida. Representa la respuesta que vuelve al frontend.

### `SubmissionRecord`
Modelo interno que representa un formulario ya registrado en memoria con su ID, fecha y numero de envio.

### `CorsConfig`
Permite que el frontend en `http://localhost:3000` pueda consumir la API sin bloqueo del navegador.

## Flujo de la aplicacion

1. El frontend envia un `POST` a `/api/form/submit`.
2. Spring convierte el JSON en un objeto `FormRequest`.
3. El controller llama a `FormService`.
4. El service valida los campos.
5. Si hay error, devuelve una respuesta `400 Bad Request`.
6. Si todo es valido, el service genera un ID y una fecha.
7. El service crea un `SubmissionRecord`.
8. El registro se guarda en una lista en memoria.
9. El backend responde con `200 OK` y un JSON de exito.

## Requisitos

- Java 17 o superior
- Maven 3.6 o superior

## Configuracion

La aplicacion usa estas propiedades principales:

- `spring.application.name=backend-form-api`
- `server.port=8080`
- `spring.jackson.serialization.indent-output=true`

## Como ejecutar el proyecto

### Opcion 1: Maven

```bash
mvn clean install
mvn spring-boot:run
```

### Opcion 2: Maven Wrapper

```bash
./mvnw spring-boot:run
```

En Windows:

```bat
mvnw.cmd spring-boot:run
```

### Opcion 3: Empaquetar y ejecutar el JAR

```bash
mvn clean package
java -jar target/backend-form-api-1.0.0.jar
```

## URL base

La aplicacion corre por defecto en:

```text
http://localhost:8080
```

## Endpoints disponibles

### 1. Verificar que la API funciona

**GET** `/api/form/`

Respuesta:

```text
Backend Form API funcionando correctamente
```

### 2. Health check

**GET** `/api/form/health`

Respuesta:

```text
Form API is running successfully on port 8080!
```

### 3. Enviar formulario

**POST** `/api/form/submit`

Headers:

```http
Content-Type: application/json
```

Body:

```json
{
  "nombre": "Juan Perez",
  "email": "juan@example.com",
  "telefono": "5551234",
  "asunto": "Consulta sobre producto",
  "mensaje": "Quisiera mas informacion sobre sus servicios"
}
```

Respuesta exitosa `200 OK`:

```json
{
  "success": true,
  "message": "¡Gracias Juan Perez! Tu solicitud fue registrada con el ticket #A1B2C3D4.",
  "processedData": "Registro #A1B2C3D4 | Folio: 1 | Fecha: 2026-03-11 15:30:00 | De: Juan Perez (juan@example.com) | Asunto: Consulta sobre producto | Total registros en sistema: 1"
}
```

Respuesta de error `400 Bad Request`:

```json
{
  "success": false,
  "message": "Error: Todos los campos son obligatorios. Por favor, completa el formulario.",
  "processedData": "Validation failed: One or more required fields are missing or empty."
}
```

### 4. Consultar todos los formularios guardados

**GET** `/api/form/submissions`

Respuesta ejemplo:

```json
[
  {
    "registrationId": "A1B2C3D4",
    "timestamp": "2026-03-11 15:30:00",
    "submissionNumber": 1,
    "formData": {
      "nombre": "Juan Perez",
      "email": "juan@example.com",
      "telefono": "5551234",
      "asunto": "Consulta sobre producto",
      "mensaje": "Quisiera mas informacion sobre sus servicios"
    }
  }
]
```

### 5. Consultar cantidad de formularios guardados

**GET** `/api/form/submissions/count`

Respuesta:

```text
Total submissions stored: 1
```

## Ejemplos de uso

### cURL

Enviar formulario:

```bash
curl -X POST http://localhost:8080/api/form/submit \
  -H "Content-Type: application/json" \
  -d '{
    "nombre":"Juan Perez",
    "email":"juan@example.com",
    "telefono":"5551234",
    "asunto":"Consulta",
    "mensaje":"Hola, quiero mas informacion"
  }'
```

Consultar registros:

```bash
curl http://localhost:8080/api/form/submissions
```

Consultar cantidad:

```bash
curl http://localhost:8080/api/form/submissions/count
```

### PowerShell

```powershell
$body = @{
  nombre   = "Juan Perez"
  email    = "juan@example.com"
  telefono = "5551234"
  asunto   = "Consulta"
  mensaje  = "Hola, quiero mas informacion"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/form/submit" `
  -Method Post `
  -Body $body `
  -ContentType "application/json"
```

## CORS

La API permite peticiones desde:

```text
http://localhost:3000
```

Metodos permitidos:

- GET
- POST
- PUT
- DELETE
- OPTIONS

## Estado y persistencia

Este proyecto no usa base de datos. Los formularios se guardan en memoria usando una lista dentro de `FormService`.

Importante:

- los datos se mantienen mientras la aplicacion siga encendida
- si el servidor se reinicia, los datos se pierden
- este comportamiento es intencional para simular un backend real sin agregar persistencia externa

## Posibles mejoras futuras

- Validacion avanzada con anotaciones como `@NotBlank` y `@Email`
- Manejo global de errores con `@ControllerAdvice`
- Logs con `Logger` en lugar de `System.out.println`
- Tests unitarios y de integracion
- Persistencia real con base de datos
- Paginacion o filtros para consultar registros

## Desarrollo y pruebas

Para compilar el proyecto:

```bash
mvn clean compile
```

Para ejecutar pruebas:

```bash
mvn test
```

## Autor

Proyecto academico de backend con Spring Boot para integracion con frontend en React.

## Licencia

Uso academico y educativo.

# 📌 Prueba Técnica – Consulta de Clientes

Este proyecto resuelve **dos puntos de la prueba técnica**:

1. **Segundo Punto**  
   Crear una API para consultar datos de un cliente por su número de identificación desde una base de datos en SQL.  
   *(Implementado en Java con Spring Boot y Maven, siguiendo arquitectura en capas).*

2. **Tercer Punto**  
   Crear un servicio REST que retorne información básica de un cliente con datos mockeados y manejo de códigos HTTP.

---

## 🛠️ Tecnologías utilizadas
- **Java 17**
- **Spring Boot 3.5.x**
- **Spring Web** (REST API)
- **Spring Data JPA** (acceso a datos)
- **Liquibase** (control de cambios en base de datos)
- **H2**
- **Swagger / Springdoc OpenAPI** (documentación de la API)
- **Maven** (gestión de dependencias)

---

## ⚙️ Requerimientos previos
- JDK 17+
- Maven 3.8+
- IDE recomendado: IntelliJ IDEA / Visual Studio Code / Eclipse

---

## 🚀 Ejecución del proyecto
- Ubicarse en la carpeta raíz del proyecto y ejecutar los comandos:
  ```bash
  mvn clean install
  mvn spring-boot:run

## 👀 Interez
- **La aplicación se levantará en el puerto 8090.**
- **Los endpoints estarán disponibles bajo el context path /api.**
- **La documentación y prueba de endpoints mediante Swagger se encuentra en:
http://localhost:8090/api/swagger-ui/index.html#/**
- Se adjunta una **colección de Postman** para facilitar las pruebas de los endpoints:  
  **`Clientes API.postman_collection.json`**
- Para facilidad de uso de la aplicacion al momento de inicar el proyecto se insertaran
algunos clientes de forma automatica en la base de datos **H2**




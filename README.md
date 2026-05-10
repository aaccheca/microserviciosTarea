# Proveedor Service (Generado con IA)

Este es un microservicio desarrollado aplicando Inteligencia Artificial (AI Skill) para gestionar proveedores dentro de un ecosistema de microservicios.

## 🚀 Características y Arquitectura
Este proyecto fue diseñado con una **Arquitectura en Capas** robusta que incluye:
- **Capa de Controladores (Controller):** Expone los endpoints RESTful (`/api/proveedores`).
- **Capa de Servicio (Service):** Contiene la lógica de negocio y aplica `@Transactional`.
- **Capa de Persistencia (Repository):** Extiende `JpaRepository` para operaciones de base de datos e integra paginación automática.
- **Capa de Datos (Entity & DTO):** Separación estricta entre el modelo de base de datos (`Proveedor`) y los objetos de transferencia expuestos a los clientes (`ProveedorCreateDTO`, `ProveedorDTO`, etc.), usando `ModelMapper` para la conversión.
- **Manejo Global de Excepciones:** Se utiliza `@RestControllerAdvice` para capturar errores de validación de campos (`@Valid`) y recursos no encontrados.

## 📦 Tecnologías
- Java 21
- Spring Boot 3.2.x
- Spring Data JPA
- H2 Database (En memoria)
- Spring Cloud Netflix Eureka Client (Para descubrimiento de servicios)
- Jakarta Validation
- ModelMapper

## 🔧 Uso de Endpoints Principales
- `GET /api/proveedores`: Listar todos con paginación (`?page=0&size=10`).
- `GET /api/proveedores/search?razonSocial={texto}`: Búsqueda dinámica con paginación.
- `GET /api/proveedores/{id}`: Obtener por ID.
- `POST /api/proveedores`: Crear un proveedor (Aplica validaciones estrictas de email y RUC).
- `PUT /api/proveedores/{id}`: Actualización completa.
- `PATCH /api/proveedores/{id}`: Actualización parcial.
- `DELETE /api/proveedores/{id}`: Eliminar registro.

## ⚙️ Integración con Eureka Server
Este servicio está configurado para registrarse automáticamente en Eureka.
Para iniciar el servicio:
```bash
mvn spring-boot:run
```
(Asegúrate de que el servidor Eureka esté corriendo en el puerto 8761 previamente).

# JDOG – FoodExpress API REST

Proyecto listo para ejecutar: Spring Boot 3.4 + PostgreSQL. Carpetas en español y metadatos con iniciales **JDOG**.

## Requisitos
- Java 17+
- Maven 3.9+
- Docker (opcional, recomendado para la base de datos)

## Pasos para ejecutar sin errores
1. **Clonar** el repo o descomprimir el ZIP.
2. **Levantar PostgreSQL** con Docker:
   ```bash
   docker compose up -d
   ```
   Esto crea la BD `foodexpress` con usuario/clave `postgres/postgres` en `localhost:5432`.
3. **Compilar y ejecutar** la API:
   ```bash
   mvn spring-boot:run
   ```
4. **Probar**:
   - Documentación Swagger: http://localhost:8080/docs
   - Importa `postman/FoodExpress.postman_collection.json` en Postman y ejecuta las peticiones en orden.

> Si no usas Docker, ajusta `src/main/resources/application.yml` con tu host/usuario/clave de PostgreSQL.

## Endpoints principales
- `/api/clientes` (GET, POST), `/api/clientes/{id}` (GET, PUT, DELETE)
- `/api/categorias` (GET, POST), `/api/categorias/{id}` (GET, PUT, DELETE)
- `/api/productos` (GET, POST), `/api/productos/{id}` (GET, PUT, DELETE)
- `/api/pedidos` (GET, POST, DELETE), `/api/pedidos/{id}/estado` (PUT)
- `/api/pagos` (GET, POST), `/api/pagos/{id}` (GET, PUT, DELETE)

## Notas
- Con Maven no necesitas configurar Lombok en el IDE; para editar con autogeneración, habilita *annotation processing*.
- `ddl-auto: update` crea/actualiza tablas automáticamente (solo para desarrollo).

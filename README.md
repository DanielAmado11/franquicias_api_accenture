# Franquicias API

API REST reactiva para gestión de franquicias, sucursales y productos. Desarrollada con Spring Boot 3, WebFlux y R2DBC.

---

## Tecnologías

- Java 17
- Spring Boot con WebFlux (programación reactiva)
- R2DBC + MySQL
- Clean Architecture
- Docker + Docker Compose
- Gradle

---

## Requisitos previos

- Docker Desktop instalado y corriendo
- Git

Sin Docker (local):

- Java 17
- MySQL 8

---

## Opción 1: Correr con Docker (recomendado)

```bash
git clone <url-del-repositorio>
cd franquicias
docker compose up --build
```

La app estará disponible en `http://localhost:8080`.

MySQL corre internamente en el puerto 3307 (para no chocar con instalaciones locales).

Para detener:

```bash
docker compose down
```

---

## Opción 2: Correr en local sin Docker

1. Crear la base de datos en MySQL:

```sql
CREATE DATABASE franquicias_db;
```

2. Ejecutar el schema:

```sql
-- Ubicado en src/main/resources/schema.sql
```

3. Configurar credenciales en `src/main/resources/application.properties`:

```properties
spring.r2dbc.url=r2dbc:mysql://localhost:3306/franquicias_db
spring.r2dbc.username=tu_usuario
spring.r2dbc.password=tu_password
```

4. Correr la aplicación:

```bash
./gradlew bootRun
```

La app estará disponible en `http://localhost:8080`.

---

## Endpoints

| Método | URL                                | Descripción                         |
| ------ | ---------------------------------- | ----------------------------------- |
| POST   | `/api/franquicias`                 | Crear franquicia                    |
| GET    | `/api/franquicias`                 | Listar franquicias                  |
| GET    | `/api/franquicias/{id}`            | Obtener franquicia por ID           |
| PATCH  | `/api/franquicias/{id}/nombre`     | Actualizar nombre de franquicia     |
| POST   | `/api/franquicias/{id}/sucursales` | Agregar sucursal                    |
| PATCH  | `/api/sucursales/{id}/nombre`      | Actualizar nombre de sucursal       |
| POST   | `/api/sucursales/{id}/productos`   | Agregar producto                    |
| DELETE | `/api/productos/{id}`              | Eliminar producto                   |
| PATCH  | `/api/productos/{id}/stock`        | Actualizar stock                    |
| PATCH  | `/api/productos/{id}/nombre`       | Actualizar nombre de producto       |
| GET    | `/api/franquicias/{id}/top-stock`  | Producto con más stock por sucursal |

---

## Ejemplos de uso

### Crear franquicia

```bash
curl -X POST http://localhost:8080/api/franquicias \
  -H "Content-Type: application/json" \
  -d '{"nombre": "McDonalds"}'
```

### Agregar sucursal

```bash
curl -X POST http://localhost:8080/api/franquicias/1/sucursales \
  -H "Content-Type: application/json" \
  -d '{"nombre": "Sucursal Norte"}'
```

### Agregar producto

```bash
curl -X POST http://localhost:8080/api/sucursales/1/productos \
  -H "Content-Type: application/json" \
  -d '{"nombre": "Big Mac", "stock": 100}'
```

### Producto con más stock por sucursal

```bash
curl http://localhost:8080/api/franquicias/1/top-stock
```

---

## Correr tests

```bash
./gradlew test
```

Reporte disponible en `build/reports/tests/test/index.html`.

---

## Arquitectura

El proyecto sigue Clean Architecture dividida en cuatro capas:

- **Domain**: entidades y contratos de repositorio, sin dependencias externas
- **Application**: casos de uso con la lógica de negocio
- **Infrastructure**: implementaciones concretas de repositorios con R2DBC
- **Presentation**: controllers HTTP y DTOs

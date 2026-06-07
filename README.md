# Legal API REST - Sistema de Gestión Legal

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.9+-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-0.12.3-000000?style=for-the-badge&logo=json-web-tokens&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI%203.0-85EA2D?style=for-the-badge&logo=swagger&logoColor=black)
![License](https://img.shields.io/badge/License-MIT-blue?style=for-the-badge)

## Descripción

**Legal API REST** es una plataforma LegalTech desarrollada con Spring Boot 3.2 para la gestión integral de documentos legales, contratos y consultas jurídicas. Diseñada para optimizar los procesos operativos de bufetes de abogados y departamentos legales.

La API proporciona una solución completa para:
- Gestión del ciclo de vida de documentos jurídicos
- Administración de contratos entre partes
- Control de consultas legales de clientes
- Autenticación segura con JWT y control de acceso basado en roles

## Arquitectura

```
src/main/java/com/carloscartagena/legalapi/
├── config/          # Configuración (Security, CORS, OpenAPI)
├── controller/      # Controladores REST
├── dto/             # Data Transfer Objects
├── exception/       # Manejo global de excepciones
├── model/           # Entidades JPA
├── repository/      # Repositorios Spring Data
├── security/        # JWT Service y Filtros
└── service/         # Lógica de negocio
```

## Tecnologías

| Tecnología | Versión | Descripción |
|---|---|---|
| Java | 17 | Lenguaje de programación |
| Spring Boot | 3.2.0 | Framework principal |
| Spring Security | 6.x | Seguridad y autenticación |
| Spring Data JPA | 3.2.x | Persistencia de datos |
| MySQL | 8.0+ | Base de datos de producción |
| H2 | - | Base de datos para tests |
| jjwt | 0.12.3 | Generación y validación JWT |
| SpringDoc OpenAPI | 2.3.0 | Documentación Swagger |
| Lombok | - | Reducción de código boilerplate |
| Maven | 3.9+ | Gestión de dependencias |

## Endpoints de la API

### Autenticación (Públicos)

| Método | Endpoint | Descripción |
|---|---|---|
| `POST` | `/api/auth/register` | Registrar nuevo usuario |
| `POST` | `/api/auth/login` | Iniciar sesión |

### Documentos Legales (Requiere JWT)

| Método | Endpoint | Roles | Descripción |
|---|---|---|---|
| `GET` | `/api/documents` | ADMIN, LAWYER | Listar todos los documentos |
| `GET` | `/api/documents/{id}` | Autenticado | Obtener documento por ID |
| `GET` | `/api/documents/client/{clientId}` | ADMIN, LAWYER | Documentos por cliente |
| `GET` | `/api/documents/lawyer/{lawyerId}` | ADMIN, LAWYER | Documentos por abogado |
| `POST` | `/api/documents` | ADMIN, LAWYER | Crear documento |
| `PUT` | `/api/documents/{id}` | ADMIN, LAWYER | Actualizar documento |
| `DELETE` | `/api/documents/{id}` | ADMIN | Eliminar documento |

### Contratos (Requiere JWT)

| Método | Endpoint | Roles | Descripción |
|---|---|---|---|
| `GET` | `/api/contracts` | ADMIN, LAWYER | Listar todos los contratos |
| `GET` | `/api/contracts/{id}` | Autenticado | Obtener contrato por ID |
| `GET` | `/api/contracts/lawyer/{lawyerId}` | ADMIN, LAWYER | Contratos por abogado |
| `GET` | `/api/contracts/type/{type}` | ADMIN, LAWYER | Contratos por tipo |
| `POST` | `/api/contracts` | ADMIN, LAWYER | Crear contrato |
| `PUT` | `/api/contracts/{id}` | ADMIN, LAWYER | Actualizar contrato |
| `DELETE` | `/api/contracts/{id}` | ADMIN | Eliminar contrato |

## Roles del Sistema

| Rol | Descripción | Permisos |
|---|---|---|
| `ADMIN` | Administrador | Acceso total al sistema |
| `LAWYER` | Abogado | CRUD de documentos y contratos |
| `USER` | Cliente | Lectura de sus propios recursos |

## Instalación y Configuración

### Requisitos Previos

- **Java 17** o superior
- **Maven 3.9+**
- **MySQL 8.0+**

### 1. Clonar el repositorio

```bash
git clone https://github.com/carloscartagena/api-rest-java.git
cd api-rest-java
```

### 2. Configurar la base de datos

```sql
CREATE DATABASE legal_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 3. Configurar variables de entorno

Editar `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/legal_db
    username: tu_usuario
    password: tu_contraseña
```

### 4. Compilar y ejecutar

```bash
# Compilar el proyecto
mvn clean install

# Ejecutar la aplicación
mvn spring-boot:run
```

### 5. Acceder a la documentación Swagger

```
http://localhost:8080/api/swagger-ui.html
```

## Ejemplo de Uso

### Registrar un usuario

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Carlos",
    "lastName": "Cartagena",
    "email": "carlos@legalapi.com",
    "password": "password123",
    "role": "LAWYER"
  }'
```

### Iniciar sesión

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "carlos@legalapi.com",
    "password": "password123"
  }'
```

### Crear un documento (con JWT)

```bash
curl -X POST http://localhost:8080/api/documents \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer {tu_token_jwt}" \
  -d '{
    "title": "Demanda Civil - Caso 001",
    "description": "Demanda por incumplimiento contractual",
    "documentType": "DEMANDA",
    "clientId": 1
  }'
```

## Testing

```bash
# Ejecutar todos los tests
mvn test

# Ejecutar tests con reporte detallado
mvn test -Dspring.profiles.active=test
```

## Estructura de Respuestas

Todas las respuestas de la API siguen un formato consistente:

```json
{
  "success": true,
  "message": "Operación exitosa",
  "data": { ... },
  "timestamp": "2024-01-15T10:30:00"
}
```

## Seguridad

- Autenticación basada en **JSON Web Tokens (JWT)**
- Contraseñas encriptadas con **BCrypt**
- Control de acceso basado en roles (**RBAC**)
- Protección CSRF deshabilitada (API REST stateless)
- Configuración CORS personalizable

## Autor

**Carlos Cartagena Álvarez**

- Abogado - Universidad Mayor de San Andrés (UMSA)
- Ingeniero - Universitat Autònoma de Barcelona (UAB)
- GitHub: [@carloscartagena](https://github.com/carloscartagena)

---

## Licencia

Este proyecto está licenciado bajo la [MIT License](https://opensource.org/licenses/MIT).

---

> Desarrollado con Spring Boot 3.2 | Java 17 | LegalTech | Bolivia

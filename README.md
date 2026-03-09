# Foro Hub API

API REST para la gestión de tópicos de un foro desarrollada con Spring Boot como parte del challenge Foro Hub de Alura Latam y Oracle Next Education.

La API permite crear, consultar, actualizar y eliminar tópicos, además de contar con autenticación mediante JWT para proteger los endpoints.

---

## Tecnologías utilizadas

- Java 17
- Spring Boot
- Spring Security
- JWT
- Spring Data JPA
- PostgreSQL
- Flyway
- Docker
- Swagger / OpenAPI
- Maven

---

## Arquitectura del proyecto

La aplicación sigue una arquitectura en capas:

Controller → Service → Repository → Database

Controller  
Gestiona las peticiones HTTP.

Service  
Contiene la lógica de negocio.

Repository  
Gestiona el acceso a la base de datos.

Database  
Persistencia en PostgreSQL.

---

## Autenticación

La API utiliza JWT para proteger los endpoints.

### Login

POST /auth/login

Body:

### Demo credentials

Para probar la autenticación puedes usar las siguientes credenciales de demostración:

```json
{
  "username": "admin",
  "password": "1234"
}
```
Respuesta:

{
"token": "JWT_TOKEN"
}

Para acceder a los endpoints protegidos debes enviar el token en el header:

Authorization: Bearer JWT_TOKEN

---

## Endpoints principales

Crear tópico

POST /topics

Listar tópicos

GET /topics

Buscar tópico por ID

GET /topics/{id}

Actualizar tópico

PUT /topics/{id}

Eliminar tópico

DELETE /topics/{id}

---

## Documentación de la API

Swagger está disponible en:

http://localhost:8080/swagger-ui/index.html

---

## Base de datos

El proyecto utiliza PostgreSQL ejecutándose con Docker.

Para levantar la base de datos:

docker compose up -d

---

## Ejecutar el proyecto

1 Clonar repositorio

git clone https://github.com/TU-USUARIO/forohub-api.git

2 Entrar al proyecto

cd forohub-api

3 Ejecutar base de datos

docker compose up -d

4 Ejecutar la aplicación

mvn spring-boot:run

---

## Funcionalidades implementadas

- CRUD de tópicos
- Validación de datos
- Prevención de tópicos duplicados
- Manejo global de errores
- Migraciones con Flyway
- Autenticación con JWT
- Seguridad con Spring Security
- Documentación con Swagger

---

## Autor

Sebastian

Proyecto desarrollado como parte del programa Oracle Next Education y Alura Latam.

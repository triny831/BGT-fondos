# BTG Funds API

API REST desarrollada en **Java 17 con Spring Boot** para la gestión de **fondos de inversión**, permitiendo a los usuarios suscribirse a fondos, cancelar suscripciones y consultar su historial de transacciones.

La aplicación sigue buenas prácticas de arquitectura backend, seguridad y pruebas unitarias.

---

# Tecnologías utilizadas

* Java 17
* Spring Boot
* Spring Data MongoDB
* Spring Security
* JWT Authentication
* Maven
* MongoDB
* Swagger / OpenAPI
* Docker
* AWS CloudFormation
* JUnit 5
* Mockito

---

# Arquitectura

La aplicación sigue una **arquitectura por capas** para mantener separación de responsabilidades.

Client
↓
Controller (REST API)
↓
Service (Lógica de negocio)
↓
Repository (Acceso a datos)
↓
MongoDB

Además incluye:

* Seguridad con **JWT**
* Manejo centralizado de **excepciones**
* **Notificaciones** por email o SMS
* **Documentación automática de API** con Swagger

---

# Modelo de Datos (MongoDB)

## User

Representa un cliente que puede suscribirse a fondos.

```json
{
  "id": "user1",
  "name": "Cliente Demo",
  "email": "cliente@test.com",
  "phone": "3001234567",
  "balance": 500000,
  "notificationPreference": "EMAIL"
}
```

---

## Fund

Representa un fondo de inversión disponible.

```json
{
  "id": "1",
  "name": "FPV_BTG_PACTUAL_RECAUDADORA",
  "minimumAmount": 75000,
  "category": "FPV"
}
```

---

## Subscription

Representa la suscripción de un usuario a un fondo.

```json
{
  "id": "sub1",
  "userId": "user1",
  "fundId": "1",
  "amount": 75000,
  "status": "ACTIVE"
}
```

---

## Transaction

Registra los movimientos realizados por el usuario.

```json
{
  "id": "tx1",
  "userId": "user1",
  "fundId": "1",
  "type": "OPEN",
  "amount": 75000,
  "date": "2026-03-11"
}
```

---

# Endpoints de la API

## Autenticación

### Login

POST

```
/api/auth/login
```

Request

```json
{
  "username": "user1",
  "password": "1234"
}
```

Response

```json
{
  "token": "jwt-token"
}
```

---

# Suscribirse a un fondo

POST

```
/api/funds/{fundId}/subscribe
```

Request

```json
{
  "userId": "user1",
  "amount": 75000
}
```

---

# Cancelar suscripción

POST

```
/api/funds/subscriptions/{subscriptionId}/cancel
```

---

# Consultar historial de transacciones

GET

```
/api/transactions/{userId}
```

---

# Seguridad

La aplicación implementa:

* **Spring Security**
* **JWT Authentication**
* **BCrypt para encriptación de contraseñas**
* Control de acceso mediante **roles**

Tipos de roles:

* CLIENT
* ADMIN

---

# Documentación de la API (Swagger)

Swagger permite visualizar y probar todos los endpoints desde el navegador.

URL:

```
http://localhost:8080/swagger-ui/index.html
```

---

# Notificaciones

Cuando un usuario se suscribe o cancela una suscripción se envía una notificación según su preferencia:

* Email
* SMS

La implementación utiliza el **patrón Strategy** para manejar diferentes tipos de notificación.

---

# Pruebas unitarias

Se implementaron pruebas unitarias utilizando:

* JUnit 5
* Mockito

Para ejecutar las pruebas:

```
mvn test
```

---

# Ejecución local

## 1. Levantar MongoDB

Si tienes MongoDB instalado:

```
mongod
```

O usando Docker:

```
docker run -p 27017:27017 mongo
```

---

## 2. Ejecutar la aplicación

```
mvn spring-boot:run
```

La API estará disponible en:

```
http://localhost:8080
```

---

# Ejecutar con Docker

## 1. Compilar proyecto

```
mvn clean package
```

Esto genera el archivo:

```
target/BGTPactual-0.0.1-SNAPSHOT.jar
```

---

## 2. Construir imagen Docker

```
docker build -t BGTPactual-0.0.1-SNAPSHOT .
```

---

## 3. Ejecutar contenedor

```
docker run -p 8080:8080 BGTPactual-0.0.1-SNAPSHOT
```

La API estará disponible en:

```
http://localhost:8080
```

Swagger:

```
http://localhost:8080/swagger-ui/index.html
```

---

# Infraestructura con AWS CloudFormation

El proyecto incluye una plantilla de infraestructura ubicada en:

```
infrastructure/cloudformation-template.yml
```

Esta plantilla permite desplegar:

* Instancia EC2
* Security Group
* Configuración básica para ejecutar la API

Para desplegar:

```
aws cloudformation create-stack \
--stack-name btg-funds-stack \
--template-body file://infrastructure/cloudformation-template.yml
```

---

# Estructura del proyecto

```
btg-funds-api
│
├── src/main/java/com/btg/funds
│   ├── config
│   ├── controller
│   ├── service
│   ├── repository
│   ├── model
│   ├── dto
│   ├── exception
│   ├── security
│
├── src/test/java
│
├── infrastructure
│   └── cloudformation-template.yml
│
├── Dockerfile
├── pom.xml
└── README.md
```

---

# Autor: Alejandro Trinidad Serrano Delgado

Desarrollado como prueba técnica para gestión de fondos de inversión utilizando **Java, Spring Boot y MongoDB**.

# 📦 Logitrack API - Sistema de Gestión Logística

![Java](https://img.shields.io/badge/Java-17-orange?style=flat-square&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.3.4-brightgreen?style=flat-square&logo=spring)
![MySQL](https://img.shields.io/badge/Database-MySQL-blue?style=flat-square&logo=mysql)
![Swagger](https://img.shields.io/badge/Docs-Swagger_OpenAPI-85ea2d?style=flat-square&logo=swagger)

**Logitrack API** es un servicio RESTful robusto diseñado para la gestión integral de envíos y paquetería. Este proyecto implementa una arquitectura limpia y sigue las mejores prácticas de desarrollo moderno con Spring Boot 3, garantizando escalabilidad, mantenibilidad y documentación automática.

---

## 🚀 Características Principales

* **Arquitectura en Capas:** Separación estricta de responsabilidades (Controller, Service, Repository, Entity).
* **DTO Pattern:** Desacople total entre la capa de persistencia y la API pública.
* **Mapeo Inteligente:** Implementación de **MapStruct** para la conversión eficiente y automática entre Entidades y DTOs.
* **Validación de Datos:** Uso de **Jakarta Validation** (`@NotNull`, `@Positive`, etc.) para asegurar la integridad de la información entrante.
* **Manejo Global de Errores:** Sistema centralizado (`@ControllerAdvice`) que captura excepciones y devuelve respuestas JSON estandarizadas (HTTP 400, 404, 500).
* **Documentación Interactiva:** Integración con **Swagger UI (OpenAPI)** para explorar y probar los endpoints visualmente.
* **Testing Automatizado:** Pruebas de integración completas usando **JUnit 5** y **MockMvc**.

---

## 🛠️ Stack Tecnológico

* **Lenguaje:** Java 17
* **Framework:** Spring Boot 3.3.4
* **Gestor de Dependencias:** Maven
* **Base de Datos:** MySQL 8.0
* **ORM:** Spring Data JPA (Hibernate)
* **Mapeo:** MapStruct 1.5.5.Final
* **Documentación:** SpringDoc OpenAPI 2.6.0
* **Utilidades:** Lombok
* **Testing:** JUnit 5, MockMvc, Hamcrest

---

## ⚙️ Pre-requisitos

Antes de iniciar, asegúrate de tener instalado:
1.  **JDK 17** o superior.
2.  **Maven 3.8+**.
3.  **MySQL Server** (corriendo en el puerto 3306).
4.  Un IDE como IntelliJ IDEA o Eclipse.

---

## 💻 Instalación y Configuración

### 1. Clonar el repositorio
```bash
git clone [https://github.com/TU_USUARIO/logitrack.git](https://github.com/TU_USUARIO/logitrack.git)
cd logitrack
```


### 2. Configurar la Base de Datos
Crea una base de datos vacía en MySQL llamada `logitrack_db`.
Luego, edita el archivo `src/main/resources/application.properties` con tus credenciales:

```properties
spring.application.name=logitrack
spring.datasource.url=jdbc:mysql://localhost:3306/logitrack_db?createDatabaseIfNotExist=true&serverTimezone=UTC
spring.datasource.username=TU_USUARIO_MYSQL
spring.datasource.password=TU_CONTRASEÑA_MYSQL
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA Config
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 3. Compilar el proyecto
```bash
mvn clean install
```

## 4. Ejecución de la Aplicación

Para ejecutar la aplicación en entorno local, usa el siguiente comando:

```bash
mvn spring-boot:run
```

La aplicación iniciará en:

```
http://localhost:8080
```

---

## 📖 Documentación de la API (Swagger)

Una vez que la aplicación esté corriendo, puedes acceder a la documentación interactiva generada automáticamente:

👉 **Swagger UI**  
```
http://localhost:8080/swagger-ui.html
```

Desde allí podrás probar todos los endpoints disponibles.

---

## 🔗 Endpoints Disponibles

| Método | Endpoint               | Descripción                         |
|------|------------------------|-------------------------------------|
| POST | `/api/shipments`       | Registrar un nuevo envío            |
| GET  | `/api/shipments`       | Listar todos los envíos             |
| GET  | `/api/shipments/{id}`  | Consultar detalle de un envío       |
| PUT  | `/api/shipments/{id}`  | Actualizar datos de un envío        |
| DELETE | `/api/shipments/{id}` | Eliminar un envío                   |

---

## 🧪 Ejecución de Tests

El proyecto incluye **tests de integración**, los cuales validan el flujo completo desde el controlador hasta la base de datos, utilizando **rollback automático** para no afectar los datos reales.

Para ejecutar los tests:

```bash
mvn test
```

---

## 📂 Estructura del Proyecto

```
src/main/java/com/logitrack/api
├── config          # Configuraciones (OpenAPI, DataSeeder)
├── controller      # Controladores REST (Entry Points)
├── dto             # Objetos de Transferencia de Datos
├── entity          # Entidades JPA (Modelo de Base de Datos)
├── exception       # Manejador Global de Errores
├── mapper          # Interfaces de MapStruct
├── repository      # Interfaces de Acceso a Datos (Spring Data)
└── service         # Lógica de Negocio (Interfaces e Implementaciones)
```

---

## 🤝 Contribución

¡Las contribuciones son bienvenidas! 🚀  

1. Haz un **Fork** del proyecto.  
2. Crea una rama para tu feature:
   ```bash
   git checkout -b feature/AmazingFeature
   ```
3. Realiza tus cambios y haz commit:
   ```bash
   git commit -m "Add some AmazingFeature"
   ```
4. Haz push a la rama:
   ```bash
   git push origin feature/AmazingFeature
   ```
5. Abre un **Pull Request**.

---

## ✒️ Autor

Camilo Villa Agudelo 
Trabajo Inicial & Desarrollo  
GitHub: https://github.com/camilovilla1998x


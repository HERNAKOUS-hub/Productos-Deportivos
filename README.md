# Catálogo de Productos Deportivos ⚙️

Aplicación web Full-Stack desarrollada con Java y Spring Boot que muestra un catálogo de equipamiento deportivo con una exclusiva estética *steampunk*. 

Este proyecto demuestra la integración de una API RESTful en el backend con una interfaz de usuario dinámica en el frontend, aplicando buenas prácticas de arquitectura de software como el uso de **DTOs (Data Transfer Objects)** para la seguridad de los datos.

## 🛠️ Stack Tecnológico

**Backend:**
* Java
* Spring Boot (Web, Data JPA)
* Patrón de Diseño DTO

**Frontend:**
* HTML5 & CSS3 (Diseño Steampunk personalizado)
* Bootstrap 5 (Diseño responsivo)
* Vanilla JavaScript & jQuery (Consumo de la API)

## 🚀 Arquitectura y Funcionamiento

El proyecto está dividido en dos capas principales que se comunican entre sí:

### 1. La Interfaz Visual (Frontend MVC)
El controlador `CatalogoController` expone la ruta principal (`/`) que sirve la vista `index.html`. Esta página incluye un diseño inmersivo y carga un script asíncrono para buscar los productos.

### 2. La API de Datos (Backend REST)
La base de datos almacena información exhaustiva de cada producto (precio, stock, material, peso, etc.) mediante la entidad `Producto`. 
Sin embargo, por razones de seguridad y eficiencia, el `ProductoService` filtra esta información y el controlador `ProductosController` expone en la ruta `/productos` únicamente un **DTO** que contiene:
* Código
* Nombre
* Descripción
* Categoría

De esta forma, datos sensibles como el stock o el precio real no quedan expuestos en la red pública.

## ⚙️ Cómo ejecutar el proyecto

1. Clona el repositorio en tu máquina local.
2. Asegúrate de tener configurada la conexión a tu base de datos relacional (MySQL/MariaDB) en el archivo `application.properties`.
3. Ejecuta la aplicación a través de tu IDE o utilizando el Wrapper de Maven (`./mvnw spring-boot:run`).
4. Abre tu navegador web y visita `http://localhost:8080/`.

---
*Desarrollado para el módulo de Desarrollo de Aplicaciones Web (DAW).*

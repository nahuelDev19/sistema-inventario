# Sistema de Inventario

## Descripción

Sistema de inventario desarrollado con Spring Boot que permite gestionar categorías y productos.

Funcionalidades principales:

* Crear y consultar categorías.
* Crear, buscar y eliminar productos.
* Búsqueda de productos mediante filtros.
* Paginación y ordenamiento de resultados.
* Validaciones de datos.
* Seguridad mediante Spring Security.
* Persistencia de datos en PostgreSQL.
* Eliminación lógica de productos mediante soft delete.
* Limpieza automática de productos eliminados mediante un proceso programado.
* Documentación interactiva de la API mediante Swagger.

### Eliminación de productos

Cuando un producto se elimina desde el endpoint, no se borra inmediatamente de la base de datos.
En su lugar, se realiza un **soft delete**, por lo que el registro permanece almacenado temporalmente.

Luego, un proceso programado se encarga de eliminar físicamente esos productos de la base de datos cada 5 minutos.

Este tiempo de borrado permanente está configurado de forma intencional para poder probar correctamente el flujo de eliminación lógica y posterior limpieza automática.

---

## Stack Tecnológico

### Backend

* Java 17
* Spring Boot 3
* Spring Data JPA
* Spring Security
* Hibernate
* Maven

### Base de Datos

* PostgreSQL

### Documentación

* Swagger / OpenAPI

### Herramientas

* Postman
* Git
* GitHub

---

## Cómo levantar el proyecto

### 1. Clonar el repositorio

```bash
git clone URL_DEL_REPOSITORIO
cd sistema-inventario
```

### 2. Configurar variables de entorno

```properties
ADMIN_USER=tu_usuario_admin
ADMIN_PASSWORD=tu_password_admin
DB_USER=tu_usuario_bd
DB_PASS=tu_password_bd
DB_URL=tu_url_de_base_de_datos
PORT=8080
```

### 3. Configurar application.yml

```yaml
spring:
  datasource:
    url: ${DB_URL}
    username: ${DB_USER}
    password: ${DB_PASS}
server:
  port: ${PORT:8080}
```

### 4. Ejecutar la aplicación

```bash
mvn spring-boot:run
```

O desde tu IDE ejecutando la clase principal:

```java
SistemaInventarioApplication
```

### 5. Verificar ejecución

La API estará disponible en:

```text
http://localhost:8080
```

La documentación de Swagger estará disponible en:

```text
http://localhost:8080/swagger-ui.html
```

o, según la configuración del proyecto:

```text
http://localhost:8080/swagger-ui/index.html
```

---

## Endpoints

### Categorías

| Método | Endpoint        | Descripción                  |
| ------ | --------------- | ---------------------------- |
| GET    | /api/categorias | Obtener todas las categorías |
| POST   | /api/categorias | Crear categoría              |

---

### Productos

| Método | Endpoint              | Descripción                                         |
| ------ | --------------------- | --------------------------------------------------- |
| GET    | /api/productos/buscar | Buscar productos con filtros                        |
| POST   | /api/productos        | Crear producto                                      |
| DELETE | /api/productos/{id}   | Eliminación lógica de producto mediante soft delete |

#### Parámetros de búsqueda

| Parámetro   | Descripción           |
| ----------- | --------------------- |
| nombre      | Nombre del producto   |
| categoriaId | ID de categoría       |
| precioMin   | Precio mínimo         |
| precioMax   | Precio máximo         |
| page        | Número de página      |
| size        | Tamaño de página      |
| sortBy      | Campo de ordenamiento |
| direction   | asc o desc            |

---

## Seguridad

La API utiliza autenticación mediante Spring Security.

Las operaciones protegidas requieren credenciales válidas.

La documentación de Swagger permite visualizar y probar los endpoints de forma interactiva, respetando la configuración de seguridad del proyecto.

---

## Autor

Nahuel

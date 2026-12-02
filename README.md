# 🌱 Raíces del Valle — API REST

![Java](https://img.shields.io/badge/Java-21-B5622F?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.2-0F2A1E?logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8-163A2A?logo=mysql&logoColor=white)
![JWT](https://img.shields.io/badge/Auth-JWT-E5A73A)
![Docker](https://img.shields.io/badge/Docker-Render-163A2A?logo=docker&logoColor=white)
![Swagger](https://img.shields.io/badge/Docs-Swagger-B5622F?logo=swagger&logoColor=white)

API REST de **Raíces del Valle**, la tienda en línea que conecta a familias campesinas e indígenas del Valle de Sibundoy (Putumayo) con compradores de la ciudad. Gestiona usuarios, autenticación, productos, pedidos y el detalle de cada pedido, y alimenta la tienda y su panel de administración.

| | Enlace |
|---|---|
| 🛒 Tienda | https://raices-del-valle.dwmotog5.workers.dev |
| ⚙️ API | https://raices-del-valle-api.onrender.com |
| 📖 Swagger | https://raices-del-valle-api.onrender.com/swagger-ui/index.html |
| 💻 Frontend | https://github.com/DwDarwin/Raices-del-valle |

> La API está en Render: si estuvo inactiva, la primera petición puede tardar cerca de un minuto.

---

## ✨ Características

- Registro e inicio de sesión con **JWT** y contraseñas cifradas con **BCrypt**.
- Roles **CLIENTE** y **ADMIN**.
- **Catálogo** con búsqueda, filtro por categoría y orden por precio.
- **Pedidos** con control de stock, código único, envío, descuento y seguimiento por estados.
- **Eliminación lógica** de productos y cuentas, para conservar el historial de ventas.
- **Documentación interactiva** en Swagger.

## 🧰 Tecnologías

**Java 21** · **Spring Boot 4** (Web, Data JPA, Validation, Security) · **JWT** · **MySQL 8** · **springdoc-openapi** · **Lombok** · **Gradle** · **Docker** · **Render**

## 🏗️ Arquitectura

API REST por capas: **Controller → Service → Repository → MySQL**, con DTOs para la entrada y salida de datos.

```
src/main/java/com/raices_del_valle
├── config/       # Seguridad, CORS, Swagger y creación del administrador
├── controller/   # Endpoints REST
├── dto/          # Objetos de entrada y salida
├── enums/        # Rol y estado del pedido
├── exception/    # Manejo global de errores
├── model/        # Entidades JPA
├── repository/   # Acceso a datos
├── security/     # Filtro y servicio JWT
└── service/      # Lógica de negocio
```

## 🗃️ Modelo de datos

```mermaid
erDiagram
    USUARIO ||--o{ PEDIDO : realiza
    PEDIDO ||--|{ DETALLE_PEDIDO : contiene
    PRODUCTO ||--o{ DETALLE_PEDIDO : aparece_en
```

## 🔌 API

| Módulo | Ruta base | Endpoints |
|---|---|---|
| Autenticación | `/auth` | 3 |
| Usuarios | `/api/usuarios` | 6 |
| Productos | `/api/productos` | 9 |
| Pedidos | `/api/pedidos` | 6 |
| Detalle de pedido | `/api/detalles-pedido` | 6 |

Los `GET` de productos y las rutas de `/auth` son públicos; el resto requiere el header `Authorization: Bearer <token>`. La documentación completa, con ejemplos para probar cada endpoint, está en **[Swagger](https://raices-del-valle-api.onrender.com/swagger-ui/index.html)**.

## 💻 Ejecutar en local

**Requisitos:** JDK 21 y MySQL 8.

1. **Clonar el repositorio**

   ```bash
   git clone https://github.com/DwDarwin/raices-del-valle-backend.git
   cd raices-del-valle-backend
   ```

2. **Crear la base de datos** ejecutando [`pruebas-postman/crear_bd_raices_del_valle.sql`](pruebas-postman/crear_bd_raices_del_valle.sql) en MySQL.

3. **Configurar las variables de entorno** (en IntelliJ: *Run › Edit Configurations › Environment variables*):

   | Variable | Descripción |
   |---|---|
   | `DB_URL` | `jdbc:mysql://localhost:3306/bd_raices_del_valle` |
   | `DB_USERNAME` / `DB_PASSWORD` | Credenciales de MySQL |
   | `JWT_SECRET` | Clave en Base64 de al menos 32 bytes |
   | `ADMIN_CORREO` / `ADMIN_CONTRASENA` | Cuenta administradora que se crea al iniciar |

4. **Ejecutar**

   ```bash
   ./gradlew bootRun        # Windows: gradlew.bat bootRun
   ```

   La API queda en `http://localhost:8080` y Swagger en `http://localhost:8080/swagger-ui/index.html`.

## 🐳 Docker

```bash
docker build -t raices-del-valle-api .
docker run -p 8080:8080 -e DB_URL=... -e DB_USERNAME=... -e DB_PASSWORD=... \
  -e JWT_SECRET=... -e ADMIN_CORREO=... -e ADMIN_CONTRASENA=... raices-del-valle-api
```

En producción, Render construye la imagen desde el `Dockerfile` con las mismas variables de entorno.

## 👥 Equipo

| Integrante | Rol | Perfiles |
|---|---|---|
| Darwin Noriega | Desarrollador | [LinkedIn](https://www.linkedin.com/in/darwin-noriega-mart%C3%ADnez-987a82205) · [GitHub](https://github.com/DwDarwin) |
| Evelyn Pascual | Scrum Master | [LinkedIn](https://www.linkedin.com/in/evelynpascual/) · [GitHub](https://github.com/elynzx) |
| Diego Moreno | Desarrollador | [LinkedIn](https://www.linkedin.com/in/diego-alejandro-moreno-aldana-a14821260/) · [GitHub](https://github.com/Diego1-1) |
| Amanda Chindoy | Desarrolladora | [LinkedIn](https://www.linkedin.com/in/amanda-carolina-c-062ab5218/) · [GitHub](https://github.com/Biaya10) |

## 📄 Licencia

Proyecto académico desarrollado como proyecto final del programa de formación de Generation Colombia. Uso educativo.

---

<p align="center">🌱 <i>Cuando conoces el origen, cada alimento sabe mejor.</i></p>

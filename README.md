# Proyecto Final — Sistema de E-Commerce (Sibelius)

API RESTful desarrollada en **Java** con **Spring Boot**, **Spring Data JPA** y **MySQL**, integrada con una interfaz web en **HTML, CSS y JavaScript**.

## Funcionalidades principales
- **Catálogo de Productos:** Listado completo (`GET /api/productos`), búsqueda por ID (`GET /api/productos/{id}`) con manejo de error `404 Not Found` y alta de productos (`POST /api/productos`).
- **Carrito y Gestión de Pedidos:** Creación de pedidos (`POST /api/pedidos`) con validación transaccional (`@Transactional`) y descuento automático de stock en MySQL.
- **Manejo de Excepciones:** Excepción personalizada `StockInsuficienteException` capturada para responder `400 Bad Request` con mensajes claros al usuario.
- **Historial de Pedidos:** Consulta de compras por usuario (`GET /api/usuarios/{usuarioId}/pedidos`).

## Cómo ejecutar el proyecto
1. Crear la base de datos `techlabdb` en MySQL y configurar usuario/contraseña en `src/main/resources/application.properties`.
2. Iniciar el servidor backend desde la raíz del proyecto:
   ```bash
   ./mvnw spring-boot:run
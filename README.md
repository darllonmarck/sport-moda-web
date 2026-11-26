# Sport Moda - Módulos web de Categorías y Productos

Aprendiz: Heksan David Rincón · Evidencia GA7-220501096-AA2-EV02

Aplicación web con **servlets, JSP y formularios HTML**, conectada a MySQL con JDBC.

## Cómo ejecutarlo
1. Instalar Maven: `sudo apt install maven`
2. Crear la base de datos: `sudo mysql < sql/sportmoda_db.sql`
3. (Si el usuario de MySQL no es `sportmoda`/`SportModa123!`) definir `SPORTMODA_DB_USER` y `SPORTMODA_DB_PASS`.
4. Ejecutar: `mvn jetty:run`
5. Abrir en el navegador: http://localhost:8081/sportmoda/

## Estructura
- `src/main/java/config`: conexión JDBC (`ConexionBD`).
- `src/main/java/model`: clases `Categoria` y `Producto`.
- `src/main/java/dao`: operaciones CRUD (`CategoriaDao`, `ProductoDao`).
- `src/main/java/servlet`: `CategoriaServlet` y `ProductoServlet` (GET y POST).
- `src/main/java/util`: validaciones y mensajes.
- `src/main/webapp`: páginas JSP, CSS y menú compartido.

## Flujo de cada módulo
Formulario HTML --POST--> Servlet (valida y procesa) --> DAO/MySQL --redirect--> GET --> Servlet consulta --> JSP muestra el resultado.

Las pruebas realizadas están en `PRUEBAS.md`.

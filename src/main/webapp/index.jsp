<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Sport Moda - Gestión de inventario</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
</head>
<body>
<%@ include file="/WEB-INF/jspf/menu.jspf" %>
<main class="contenedor">
    <h1>Gestión de inventario</h1>
    <p class="subtitulo">Sistema web para una tienda de ropa casual. Elige un módulo para empezar.</p>
    <div class="tarjetas">
        <a class="tarjeta" href="${pageContext.request.contextPath}/categorias">
            <h2>Módulo de categorías</h2>
            <p>Registrar, consultar, actualizar y eliminar las categorías de ropa.</p>
        </a>
        <a class="tarjeta" href="${pageContext.request.contextPath}/productos">
            <h2>Módulo de productos</h2>
            <p>Gestionar las prendas del inventario y detectar los productos con stock bajo.</p>
        </a>
    </div>
</main>
</body>
</html>

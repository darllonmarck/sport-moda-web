<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Categorías - Sport Moda</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
</head>
<body>
<%@ include file="/WEB-INF/jspf/menu.jspf" %>
<main class="contenedor">
    <h1>Gestión de categorías</h1>
    <p class="subtitulo">Registra y administra las categorías de ropa de la tienda.</p>

    <c:if test="${not empty mensajeTexto}">
        <div class="aviso ${mensajeEsError ? 'error' : 'exito'}"><c:out value="${mensajeTexto}"/></div>
    </c:if>

    <!-- Formulario HTML: envía los datos por POST al servlet /categorias -->
    <section class="panel">
        <h2><c:out value="${empty categoriaEditar ? 'Nueva categoría' : 'Editar categoría'}"/></h2>
        <form method="post" action="${pageContext.request.contextPath}/categorias">
            <input type="hidden" name="accion" value="${empty categoriaEditar ? 'crear' : 'actualizar'}">
            <input type="hidden" name="id" value="${categoriaEditar.idCategoria}">

            <label for="nombre">Nombre</label>
            <input type="text" id="nombre" name="nombre" maxlength="100" required
                   value="<c:out value='${categoriaEditar.nombreCategoria}'/>">

            <label for="descripcion">Descripción</label>
            <input type="text" id="descripcion" name="descripcion" maxlength="255"
                   value="<c:out value='${categoriaEditar.descripcion}'/>">

            <div class="botones">
                <button type="submit" class="boton">
                    <c:out value="${empty categoriaEditar ? 'Guardar categoría' : 'Guardar cambios'}"/>
                </button>
                <c:if test="${not empty categoriaEditar}">
                    <a class="boton secundario" href="${pageContext.request.contextPath}/categorias">Cancelar</a>
                </c:if>
            </div>
        </form>
    </section>

    <!-- Resultado de la consulta (GET): lista enviada por el servlet -->
    <section class="panel">
        <h2>Categorías registradas</h2>
        <table>
            <thead>
            <tr><th>Id</th><th>Nombre</th><th>Descripción</th><th>Estado</th><th>Acciones</th></tr>
            </thead>
            <tbody>
            <c:forEach var="categoria" items="${listaCategorias}">
                <tr>
                    <td><c:out value="${categoria.idCategoria}"/></td>
                    <td><c:out value="${categoria.nombreCategoria}"/></td>
                    <td><c:out value="${categoria.descripcion}"/></td>
                    <td><c:out value="${categoria.estaActiva ? 'Activa' : 'Inactiva'}"/></td>
                    <td class="acciones">
                        <a class="enlace" href="${pageContext.request.contextPath}/categorias?accion=editar&id=${categoria.idCategoria}">Editar</a>
                        <form method="post" action="${pageContext.request.contextPath}/categorias"
                              onsubmit="return confirm('¿Eliminar esta categoría?');">
                            <input type="hidden" name="accion" value="eliminar">
                            <input type="hidden" name="id" value="${categoria.idCategoria}">
                            <button type="submit" class="boton peligro">Eliminar</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty listaCategorias}">
                <tr><td colspan="5">No hay categorías registradas.</td></tr>
            </c:if>
            </tbody>
        </table>
    </section>
</main>
</body>
</html>

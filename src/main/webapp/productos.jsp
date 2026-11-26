<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Productos - Sport Moda</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
</head>
<body>
<%@ include file="/WEB-INF/jspf/menu.jspf" %>
<main class="contenedor">
    <h1>Gestión de productos</h1>
    <p class="subtitulo">Consulta y administra las prendas del inventario.</p>

    <c:if test="${not empty mensajeTexto}">
        <div class="aviso ${mensajeEsError ? 'error' : 'exito'}"><c:out value="${mensajeTexto}"/></div>
    </c:if>

    <!-- Formulario HTML: envía los datos por POST al servlet /productos -->
    <section class="panel">
        <h2><c:out value="${empty productoEditar ? 'Nuevo producto' : 'Editar producto'}"/></h2>
        <form method="post" action="${pageContext.request.contextPath}/productos">
            <input type="hidden" name="accion" value="${empty productoEditar ? 'crear' : 'actualizar'}">
            <input type="hidden" name="id" value="${productoEditar.idProducto}">

            <div class="fila">
                <div>
                    <label for="codigo">Código</label>
                    <input type="text" id="codigo" name="codigo" maxlength="30" required
                           value="<c:out value='${productoEditar.codigoProducto}'/>">
                </div>
                <div>
                    <label for="nombre">Nombre</label>
                    <input type="text" id="nombre" name="nombre" maxlength="150" required
                           value="<c:out value='${productoEditar.nombreProducto}'/>">
                </div>
                <div>
                    <label for="idCategoria">Categoría</label>
                    <select id="idCategoria" name="idCategoria" required>
                        <option value="">Selecciona...</option>
                        <c:forEach var="categoria" items="${listaCategorias}">
                            <option value="${categoria.idCategoria}"
                                    ${categoria.idCategoria == productoEditar.idCategoria ? 'selected' : ''}>
                                <c:out value="${categoria.nombreCategoria}"/>
                            </option>
                        </c:forEach>
                    </select>
                </div>
            </div>

            <div class="fila">
                <div>
                    <label for="talla">Talla</label>
                    <input type="text" id="talla" name="talla" maxlength="10"
                           value="<c:out value='${productoEditar.talla}'/>">
                </div>
                <div>
                    <label for="color">Color</label>
                    <input type="text" id="color" name="color" maxlength="40"
                           value="<c:out value='${productoEditar.color}'/>">
                </div>
                <div>
                    <label for="precio">Precio de venta</label>
                    <input type="number" id="precio" name="precio" min="0" step="0.01" required
                           value="<c:out value='${productoEditar.precioVenta}'/>">
                </div>
            </div>

            <div class="fila">
                <div>
                    <label for="stockActual">Stock actual</label>
                    <input type="number" id="stockActual" name="stockActual" min="0" required
                           value="<c:out value='${productoEditar.stockActual}'/>">
                </div>
                <div>
                    <label for="stockMinimo">Stock mínimo</label>
                    <input type="number" id="stockMinimo" name="stockMinimo" min="0" required
                           value="<c:out value='${productoEditar.stockMinimo}'/>">
                </div>
            </div>

            <div class="botones">
                <button type="submit" class="boton">
                    <c:out value="${empty productoEditar ? 'Guardar producto' : 'Guardar cambios'}"/>
                </button>
                <c:if test="${not empty productoEditar}">
                    <a class="boton secundario" href="${pageContext.request.contextPath}/productos">Cancelar</a>
                </c:if>
            </div>
        </form>
    </section>

    <!-- Resultado de la consulta (GET): lista enviada por el servlet -->
    <section class="panel">
        <div class="encabezado-panel">
            <h2><c:out value="${soloStockBajo ? 'Productos con stock bajo' : 'Productos registrados'}"/></h2>
            <c:choose>
                <c:when test="${soloStockBajo}">
                    <a class="enlace" href="${pageContext.request.contextPath}/productos">Ver todos</a>
                </c:when>
                <c:otherwise>
                    <a class="enlace" href="${pageContext.request.contextPath}/productos?filtro=stockBajo">Ver solo stock bajo</a>
                </c:otherwise>
            </c:choose>
        </div>
        <table>
            <thead>
            <tr>
                <th>Id</th><th>Código</th><th>Nombre</th><th>Categoría</th><th>Talla</th><th>Color</th>
                <th>Precio</th><th>Stock</th><th>Estado</th><th>Acciones</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="producto" items="${listaProductos}">
                <tr>
                    <td><c:out value="${producto.idProducto}"/></td>
                    <td><c:out value="${producto.codigoProducto}"/></td>
                    <td><c:out value="${producto.nombreProducto}"/></td>
                    <td><c:out value="${producto.nombreCategoria}"/></td>
                    <td><c:out value="${producto.talla}"/></td>
                    <td><c:out value="${producto.color}"/></td>
                    <td>$<fmt:formatNumber value="${producto.precioVenta}" pattern="#,##0"/></td>
                    <td><c:out value="${producto.stockActual}"/> (mín. <c:out value="${producto.stockMinimo}"/>)</td>
                    <td>
                        <c:choose>
                            <c:when test="${producto.stockActual <= producto.stockMinimo}"><span class="etiqueta bajo">Stock bajo</span></c:when>
                            <c:otherwise><span class="etiqueta ok">Disponible</span></c:otherwise>
                        </c:choose>
                    </td>
                    <td class="acciones">
                        <a class="enlace" href="${pageContext.request.contextPath}/productos?accion=editar&id=${producto.idProducto}">Editar</a>
                        <form method="post" action="${pageContext.request.contextPath}/productos"
                              onsubmit="return confirm('¿Eliminar este producto?');">
                            <input type="hidden" name="accion" value="eliminar">
                            <input type="hidden" name="id" value="${producto.idProducto}">
                            <button type="submit" class="boton peligro">Eliminar</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty listaProductos}">
                <tr><td colspan="10">No hay productos para mostrar.</td></tr>
            </c:if>
            </tbody>
        </table>
    </section>
</main>
</body>
</html>

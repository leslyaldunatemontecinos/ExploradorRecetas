<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Detalle de la Receta</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css' />">
</head>
<body>
    
    </body class="box-principal">
    <c:choose>
        <c:when test="${ingredientes != null}">
            <h1>Receta de: ${nombreReceta}</h1>
            <h3>Ingredientes necesarios:</h3>
            <ul class="lista-ingredientes">
                <c:forEach var="ingrediente" items="${ingredientes}">
                    <li>${ingrediente}</li>
                </c:forEach>
            </ul>
        </c:when>
        
        
        <c:otherwise>
            <div class="alerta-error">
                <h2> &#9888; Lo sentimos!</h2>
                <p>La receta <strong>"${nombreReceta}"</strong> no se encuentra en nuestra lista.</p>
            </div>
        </c:otherwise>
    </c:choose>
        
    <br>
    <a href="/recetas" class="link-volver">Volver al menú</a>
    </div>

</body>
</html>

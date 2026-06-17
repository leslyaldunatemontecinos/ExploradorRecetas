<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Explorador de Recetas</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css' />">
</head>
<body>
    
    <div class="box-principal">
        <h1>&#127859; Libro de Recetas</h1>
        <p>Selecciona una receta para ver sus ingredientes:</p>
        
        <ul class="lista-links">
            <c:forEach var="receta" items="${listaRecetas}">
                <li>
                    <a href="/recetas/${receta}" class="btn-receta">${receta}</a>
                </li>
            </c:forEach>
        </ul>
    </div>
    
</body>
</html>
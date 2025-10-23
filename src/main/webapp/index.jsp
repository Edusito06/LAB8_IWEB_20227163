<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Sistema de Gestión - Librería</title>
</head>
<body>
    <h1>Sistema de Gestión - Librería</h1>
    
    <h2>Gestión de Libros</h2>
    <ul>
        <li><a href="<%= request.getContextPath() %>/libros">Ver Catálogo de Libros</a></li>
        <li><a href="<%= request.getContextPath() %>/libros?action=crear">Agregar Nuevo Libro</a></li>
    </ul>
</body>
</html>
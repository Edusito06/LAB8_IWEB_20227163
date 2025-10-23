<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.example.lab6_20227163.beans.Genero" %>
<%@ page import="com.example.lab6_20227163.beans.Editorial" %>
<%@ page import="java.util.ArrayList" %>
<!DOCTYPE html>
<html>
<head>
    <title>Crear Libro</title>
</head>
<body>
    <h1>Crear Nuevo Libro</h1>
    
    <form method="post" action="<%= request.getContextPath() %>/libros">
        <input type="hidden" name="action" value="guardar">
        
        <label>Título:</label><br>
        <input type="text" name="titulo" required maxlength="150"><br><br>
        
        <label>Autor:</label><br>
        <input type="text" name="autor" required maxlength="120"><br><br>
        
        <label>Páginas:</label><br>
        <input type="number" name="paginas" required min="1"><br><br>
        
        <label>Premios:</label><br>
        <input type="number" name="premios" required min="0" value="0"><br><br>
        
        <label>Género:</label><br>
        <select name="generoId" required>
            <option value="">Seleccione un género</option>
            <%
                ArrayList<Genero> generos = (ArrayList<Genero>) request.getAttribute("generos");
                if (generos != null) {
                    for (Genero genero : generos) {
            %>
                        <option value="<%= genero.getId() %>"><%= genero.getNombre() %></option>
            <%
                    }
                }
            %>
        </select><br><br>
        
        <label>Editorial:</label><br>
        <select name="editorialId" required>
            <option value="">Seleccione una editorial</option>
            <%
                ArrayList<Editorial> editoriales = (ArrayList<Editorial>) request.getAttribute("editoriales");
                if (editoriales != null) {
                    for (Editorial editorial : editoriales) {
            %>
                        <option value="<%= editorial.getId() %>"><%= editorial.getNombre() %></option>
            <%
                    }
                }
            %>
        </select><br><br>
        
        <button type="submit">Guardar</button>
        <a href="<%= request.getContextPath() %>/libros">Cancelar</a>
    </form>
</body>
</html>

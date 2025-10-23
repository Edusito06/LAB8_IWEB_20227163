<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.example.lab6_20227163.beans.Libro" %>
<%@ page import="com.example.lab6_20227163.beans.Genero" %>
<%@ page import="com.example.lab6_20227163.beans.Editorial" %>
<%@ page import="java.util.ArrayList" %>
<!DOCTYPE html>
<html>
<head>
    <title>Lista de Libros</title>
</head>
<body>
    <h1>Lista de Libros</h1>
    
    <% String mensaje = (String) request.getAttribute("mensaje"); %>
    <% if (mensaje != null) { %>
        <p><strong><%= mensaje %></strong></p>
    <% } %>
    
    <% String error = (String) request.getAttribute("error"); %>
    <% if (error != null) { %>
        <p><strong><%= error %></strong></p>
    <% } %>
    
    <p><a href="<%= request.getContextPath() %>/libros?action=crear">Crear Nuevo Libro</a></p>
    
    <h2>Filtros</h2>
    <form method="get" action="<%= request.getContextPath() %>/libros">
        <label>Género:</label>
        <select name="generoId">
            <option value="">Todos</option>
            <%
                ArrayList<Genero> generos = (ArrayList<Genero>) request.getAttribute("generos");
                String generoSeleccionado = (String) request.getAttribute("generoSeleccionado");
                
                if (generos != null) {
                    for (Genero genero : generos) {
                        String selected = "";
                        if (generoSeleccionado != null && 
                            generoSeleccionado.equals(String.valueOf(genero.getId()))) {
                            selected = "selected";
                        }
            %>
                        <option value="<%= genero.getId() %>" <%= selected %>><%= genero.getNombre() %></option>
            <%
                    }
                }
            %>
        </select>
        
        <label>Editorial:</label>
        <select name="editorialId">
            <option value="">Todas</option>
            <%
                ArrayList<Editorial> editoriales = (ArrayList<Editorial>) request.getAttribute("editoriales");
                String editorialSeleccionada = (String) request.getAttribute("editorialSeleccionada");
                
                if (editoriales != null) {
                    for (Editorial editorial : editoriales) {
                        String selected = "";
                        if (editorialSeleccionada != null && 
                            editorialSeleccionada.equals(String.valueOf(editorial.getId()))) {
                            selected = "selected";
                        }
            %>
                        <option value="<%= editorial.getId() %>" <%= selected %>><%= editorial.getNombre() %></option>
            <%
                    }
                }
            %>
        </select>
        
        <button type="submit">Filtrar</button>
        <a href="<%= request.getContextPath() %>/libros">Limpiar Filtros</a>
    </form>
    
    <h2>Libros</h2>
    <table border="1">
        <thead>
            <tr>
                <th>ID</th>
                <th>Título</th>
                <th>Autor</th>
                <th>Páginas</th>
                <th>Premios</th>
                <th>Género</th>
                <th>Editorial</th>
                <th>Acciones</th>
            </tr>
        </thead>
        <tbody>
            <%
                ArrayList<Libro> libros = (ArrayList<Libro>) request.getAttribute("libros");
                
                if (libros != null && !libros.isEmpty()) {
                    for (Libro libro : libros) {
            %>
                        <tr>
                            <td><%= libro.getId() %></td>
                            <td><%= libro.getTitulo() %></td>
                            <td><%= libro.getAutor() %></td>
                            <td><%= libro.getPaginas() %></td>
                            <td><%= libro.getPremios() %></td>
                            <td><%= libro.getNombreGenero() %></td>
                            <td><%= libro.getNombreEditorial() %></td>
                            <td>
                                <% if (libro.getPremios() == 0) { %>
                                    <a href="<%= request.getContextPath() %>/libros?action=eliminar&id=<%= libro.getId() %>" 
                                       onclick="return confirm('¿Está seguro de eliminar el libro?')">
                                        Eliminar
                                    </a>
                                <% } else { %>
                                    No se puede eliminar
                                <% } %>
                            </td>
                        </tr>
            <%
                    }
                } else {
            %>
                    <tr>
                        <td colspan="8">No se encontraron libros</td>
                    </tr>
            <%
                }
            %>
        </tbody>
    </table>
    
    <p><a href="<%= request.getContextPath() %>/">Volver al Inicio</a></p>
</body>
</html>

package com.example.lab6_20227163.servlets;

import com.example.lab6_20227163.beans.Editorial;
import com.example.lab6_20227163.beans.Genero;
import com.example.lab6_20227163.beans.Libro;
import com.example.lab6_20227163.daos.EditorialDao;
import com.example.lab6_20227163.daos.GeneroDao;
import com.example.lab6_20227163.daos.LibroDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;

@WebServlet(name = "LibroServlet", urlPatterns = {"/libros"})
public class LibroServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "listar";
        
        switch (action) {
            case "crear":
                mostrarFormularioCrear(request, response);
                break;
            case "eliminar":
                eliminarLibro(request, response);
                break;
            default:
                listarLibros(request, response);
                break;
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        guardarLibro(request, response);
    }
    
    private void listarLibros(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        LibroDao libroDao = new LibroDao();
        GeneroDao generoDao = new GeneroDao();
        EditorialDao editorialDao = new EditorialDao();
        
        String generoIdParam = request.getParameter("generoId");
        String editorialIdParam = request.getParameter("editorialId");
        
        ArrayList<Libro> libros;
        
        if (generoIdParam != null && !generoIdParam.isEmpty() && 
            editorialIdParam != null && !editorialIdParam.isEmpty()) {
            libros = libroDao.listarLibrosPorGeneroYEditorial(
                Integer.parseInt(generoIdParam), 
                Integer.parseInt(editorialIdParam));
        } else if (generoIdParam != null && !generoIdParam.isEmpty()) {
            libros = libroDao.listarLibrosPorGenero(Integer.parseInt(generoIdParam));
        } else if (editorialIdParam != null && !editorialIdParam.isEmpty()) {
            libros = libroDao.listarLibrosPorEditorial(Integer.parseInt(editorialIdParam));
        } else {
            libros = libroDao.listarLibros();
        }
        
        request.setAttribute("libros", libros);
        request.setAttribute("generos", generoDao.listarGeneros());
        request.setAttribute("editoriales", editorialDao.listarEditoriales());
        request.setAttribute("generoSeleccionado", generoIdParam);
        request.setAttribute("editorialSeleccionada", editorialIdParam);
        
        request.getRequestDispatcher("/pages/listaLibros.jsp").forward(request, response);
    }
    
    private void mostrarFormularioCrear(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        GeneroDao generoDao = new GeneroDao();
        EditorialDao editorialDao = new EditorialDao();
        
        request.setAttribute("generos", generoDao.listarGeneros());
        request.setAttribute("editoriales", editorialDao.listarEditoriales());
        
        request.getRequestDispatcher("/pages/crearLibro.jsp").forward(request, response);
    }
    
    private void guardarLibro(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        Libro libro = new Libro();
        libro.setTitulo(request.getParameter("titulo"));
        libro.setAutor(request.getParameter("autor"));
        libro.setPaginas(Integer.parseInt(request.getParameter("paginas")));
        libro.setPremios(Integer.parseInt(request.getParameter("premios")));
        libro.setGeneroId(Integer.parseInt(request.getParameter("generoId")));
        libro.setEditorialId(Integer.parseInt(request.getParameter("editorialId")));
        
        LibroDao libroDao = new LibroDao();
        libroDao.crear(libro);
        
        response.sendRedirect(request.getContextPath() + "/libros");
    }
    
    private void eliminarLibro(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        LibroDao libroDao = new LibroDao();
        libroDao.eliminar(id);
        response.sendRedirect(request.getContextPath() + "/libros");
    }
}

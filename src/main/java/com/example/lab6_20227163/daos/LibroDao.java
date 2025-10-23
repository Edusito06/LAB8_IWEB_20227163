package com.example.lab6_20227163.daos;

import com.example.lab6_20227163.beans.Libro;
import java.sql.*;
import java.util.ArrayList;

public class LibroDao extends DaoBase {
    
    public ArrayList<Libro> listarLibros() {
        ArrayList<Libro> libros = new ArrayList<>();
        String sql = "SELECT l.id, l.titulo, l.autor, l.paginas, l.premios, " +
                    "l.genero_id, l.editorial_id, " +
                    "g.nombre AS nombre_genero, e.nombre AS nombre_editorial " +
                    "FROM libro l " +
                    "INNER JOIN genero g ON l.genero_id = g.id " +
                    "INNER JOIN editorial e ON l.editorial_id = e.id " +
                    "ORDER BY l.id";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                Libro libro = new Libro();
                libro.setId(rs.getInt("id"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setAutor(rs.getString("autor"));
                libro.setPaginas(rs.getInt("paginas"));
                libro.setPremios(rs.getInt("premios"));
                libro.setGeneroId(rs.getInt("genero_id"));
                libro.setEditorialId(rs.getInt("editorial_id"));
                libro.setNombreGenero(rs.getString("nombre_genero"));
                libro.setNombreEditorial(rs.getString("nombre_editorial"));
                libros.add(libro);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return libros;
    }
    
    public ArrayList<Libro> listarLibrosPorGenero(int generoId) {
        ArrayList<Libro> libros = new ArrayList<>();
        String sql = "SELECT l.id, l.titulo, l.autor, l.paginas, l.premios, " +
                    "l.genero_id, l.editorial_id, " +
                    "g.nombre AS nombre_genero, e.nombre AS nombre_editorial " +
                    "FROM libro l " +
                    "INNER JOIN genero g ON l.genero_id = g.id " +
                    "INNER JOIN editorial e ON l.editorial_id = e.id " +
                    "WHERE l.genero_id = ? " +
                    "ORDER BY l.id";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, generoId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Libro libro = new Libro();
                    libro.setId(rs.getInt("id"));
                    libro.setTitulo(rs.getString("titulo"));
                    libro.setAutor(rs.getString("autor"));
                    libro.setPaginas(rs.getInt("paginas"));
                    libro.setPremios(rs.getInt("premios"));
                    libro.setGeneroId(rs.getInt("genero_id"));
                    libro.setEditorialId(rs.getInt("editorial_id"));
                    libro.setNombreGenero(rs.getString("nombre_genero"));
                    libro.setNombreEditorial(rs.getString("nombre_editorial"));
                    libros.add(libro);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return libros;
    }
    
    public ArrayList<Libro> listarLibrosPorEditorial(int editorialId) {
        ArrayList<Libro> libros = new ArrayList<>();
        String sql = "SELECT l.id, l.titulo, l.autor, l.paginas, l.premios, " +
                    "l.genero_id, l.editorial_id, " +
                    "g.nombre AS nombre_genero, e.nombre AS nombre_editorial " +
                    "FROM libro l " +
                    "INNER JOIN genero g ON l.genero_id = g.id " +
                    "INNER JOIN editorial e ON l.editorial_id = e.id " +
                    "WHERE l.editorial_id = ? " +
                    "ORDER BY l.id";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, editorialId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Libro libro = new Libro();
                    libro.setId(rs.getInt("id"));
                    libro.setTitulo(rs.getString("titulo"));
                    libro.setAutor(rs.getString("autor"));
                    libro.setPaginas(rs.getInt("paginas"));
                    libro.setPremios(rs.getInt("premios"));
                    libro.setGeneroId(rs.getInt("genero_id"));
                    libro.setEditorialId(rs.getInt("editorial_id"));
                    libro.setNombreGenero(rs.getString("nombre_genero"));
                    libro.setNombreEditorial(rs.getString("nombre_editorial"));
                    libros.add(libro);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return libros;
    }
    
    public ArrayList<Libro> listarLibrosPorGeneroYEditorial(int generoId, int editorialId) {
        ArrayList<Libro> libros = new ArrayList<>();
        String sql = "SELECT l.id, l.titulo, l.autor, l.paginas, l.premios, " +
                    "l.genero_id, l.editorial_id, " +
                    "g.nombre AS nombre_genero, e.nombre AS nombre_editorial " +
                    "FROM libro l " +
                    "INNER JOIN genero g ON l.genero_id = g.id " +
                    "INNER JOIN editorial e ON l.editorial_id = e.id " +
                    "WHERE l.genero_id = ? AND l.editorial_id = ? " +
                    "ORDER BY l.id";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, generoId);
            pstmt.setInt(2, editorialId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Libro libro = new Libro();
                    libro.setId(rs.getInt("id"));
                    libro.setTitulo(rs.getString("titulo"));
                    libro.setAutor(rs.getString("autor"));
                    libro.setPaginas(rs.getInt("paginas"));
                    libro.setPremios(rs.getInt("premios"));
                    libro.setGeneroId(rs.getInt("genero_id"));
                    libro.setEditorialId(rs.getInt("editorial_id"));
                    libro.setNombreGenero(rs.getString("nombre_genero"));
                    libro.setNombreEditorial(rs.getString("nombre_editorial"));
                    libros.add(libro);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return libros;
    }
    
    @Override
    public boolean crear(Object objeto) {
        Libro libro = (Libro) objeto;
        String sql = "INSERT INTO libro (titulo, autor, paginas, premios, genero_id, editorial_id) " +
                    "VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, libro.getTitulo());
            pstmt.setString(2, libro.getAutor());
            pstmt.setInt(3, libro.getPaginas());
            pstmt.setInt(4, libro.getPremios());
            pstmt.setInt(5, libro.getGeneroId());
            pstmt.setInt(6, libro.getEditorialId());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean eliminar(int id) {
        String sqlVerificar = "SELECT premios FROM libro WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlVerificar)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next() && rs.getInt("premios") == 0) {
                    String sqlEliminar = "DELETE FROM libro WHERE id = ?";
                    try (PreparedStatement pstmtEliminar = conn.prepareStatement(sqlEliminar)) {
                        pstmtEliminar.setInt(1, id);
                        return pstmtEliminar.executeUpdate() > 0;
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}

package com.example.lab6_20227163.daos;

import com.example.lab6_20227163.beans.Genero;
import java.sql.*;
import java.util.ArrayList;

public class GeneroDao extends DaoBase {
    
    public ArrayList<Genero> listarGeneros() {
        ArrayList<Genero> generos = new ArrayList<>();
        String sql = "SELECT id, nombre FROM genero ORDER BY nombre";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                Genero genero = new Genero();
                genero.setId(rs.getInt("id"));
                genero.setNombre(rs.getString("nombre"));
                generos.add(genero);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return generos;
    }
    
    @Override
    public boolean crear(Object objeto) {
        Genero genero = (Genero) objeto;
        String sql = "INSERT INTO genero (nombre) VALUES (?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, genero.getNombre());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM genero WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

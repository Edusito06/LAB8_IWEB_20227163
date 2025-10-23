package com.example.lab6_20227163.daos;

import com.example.lab6_20227163.beans.Editorial;
import java.sql.*;
import java.util.ArrayList;

public class EditorialDao extends DaoBase {
    
    public ArrayList<Editorial> listarEditoriales() {
        ArrayList<Editorial> editoriales = new ArrayList<>();
        String sql = "SELECT id, nombre FROM editorial ORDER BY nombre";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                Editorial editorial = new Editorial();
                editorial.setId(rs.getInt("id"));
                editorial.setNombre(rs.getString("nombre"));
                editoriales.add(editorial);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return editoriales;
    }
    
    @Override
    public boolean crear(Object objeto) {
        Editorial editorial = (Editorial) objeto;
        String sql = "INSERT INTO editorial (nombre) VALUES (?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, editorial.getNombre());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM editorial WHERE id = ?";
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

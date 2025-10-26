package com.imperiopadel.dao;

import com.imperiopadel.model.Socio;
import com.imperiopadel.util.DB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class SocioDAO {

    public List<Socio> buscarPorNombre(String nombreOApellido) throws Exception {
        List<Socio> out = new ArrayList<>();
        String sql = "SELECT id, nombre, apellido, telefono, mail, estadoCuota " +
                     "FROM Socio " +
                     "WHERE nombre LIKE ? OR apellido LIKE ? " +
                     "ORDER BY apellido, nombre";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            String like = "%" + nombreOApellido + "%";
            ps.setString(1, like);
            ps.setString(2, like);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    out.add(new Socio(
                            rs.getInt(1),
                            rs.getString(2),
                            rs.getString(3),
                            rs.getString(4),
                            rs.getString(5),
                            rs.getString(6)
                    ));
                }
            }
        }
        return out;
    }

    public Socio obtenerPorId(int id) throws Exception {
        String sql = "SELECT id, nombre, apellido, telefono, mail, estadoCuota FROM Socio WHERE id=?";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Socio(
                            rs.getInt(1),
                            rs.getString(2),
                            rs.getString(3),
                            rs.getString(4),
                            rs.getString(5),
                            rs.getString(6)
                    );
                }
            }
        }
        return null;
    }

    public List<Socio> listarTodos() throws Exception {
        List<Socio> out = new ArrayList<>();
        String sql = "SELECT id, nombre, apellido, telefono, mail, estadoCuota FROM Socio ORDER BY id";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                out.add(new Socio(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4),
                        rs.getString(5),
                        rs.getString(6)
                ));
            }
        }
        return out;
    }

    public boolean actualizarEstadoCuota(int socioId, String nuevoEstado) throws Exception {
        String sql = "UPDATE Socio SET estadoCuota=? WHERE id=?";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, nuevoEstado);
            ps.setInt(2, socioId);
            return ps.executeUpdate() > 0;
        }
    }

    public int crear(String nombre, String apellido, String telefono, String mail, String estadoCuota) throws Exception {
        String sql = "INSERT INTO Socio (nombre, apellido, telefono, mail, estadoCuota) VALUES (?,?,?,?,?)";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nombre);
            ps.setString(2, apellido);
            ps.setString(3, telefono);
            ps.setString(4, mail);
            ps.setString(5, estadoCuota);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                return keys.next() ? keys.getInt(1) : 0;
            }
        }
    }

    public boolean eliminar(int socioId) throws Exception {
        String sql = "DELETE FROM Socio WHERE id=?";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, socioId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean existe(int socioId) throws Exception {
        String sql = "SELECT 1 FROM Socio WHERE id=?";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, socioId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}

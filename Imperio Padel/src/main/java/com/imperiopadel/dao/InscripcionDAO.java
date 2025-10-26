package com.imperiopadel.dao;

import com.imperiopadel.model.Torneo;
import com.imperiopadel.util.DB;
import java.sql.*;
import java.util.*;

public class InscripcionDAO {

    public boolean inscribir(int socioId, int torneoId) throws Exception {
        if (estaInscripto(socioId, torneoId)) {
            return false;
        }
        String sql = "INSERT INTO Inscripcion(socioId,torneoId) VALUES (?,?)";
        try ( Connection c = DB.getConnection();  PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, socioId);
            ps.setInt(2, torneoId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean desinscribir(int socioId, int torneoId) throws Exception {
        String sql = "DELETE FROM Inscripcion WHERE socioId=? AND torneoId=?";
        try ( Connection c = DB.getConnection();  PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, socioId);
            ps.setInt(2, torneoId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean estaInscripto(int socioId, int torneoId) throws Exception {
        String sql = "SELECT 1 FROM Inscripcion WHERE socioId=? AND torneoId=?";
        try ( Connection c = DB.getConnection();  PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, socioId);
            ps.setInt(2, torneoId);
            try ( ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public List<Torneo> torneosDeSocio(int socioId) throws Exception {
        String sql = "SELECT t.id,t.nombre,t.tipo,t.fecha,t.categoria FROM Inscripcion i JOIN Torneo t ON t.id=i.torneoId WHERE i.socioId=? ORDER BY t.fecha";
        List<Torneo> out = new ArrayList<>();
        try ( Connection c = DB.getConnection();  PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, socioId);
            try ( ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    out.add(new Torneo(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getDate(4).toLocalDate(), rs.getString(5)));
                }
            }
        }
        return out;
    }
}

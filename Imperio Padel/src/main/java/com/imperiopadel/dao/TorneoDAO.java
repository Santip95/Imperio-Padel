package com.imperiopadel.dao;

import com.imperiopadel.model.Torneo;
import com.imperiopadel.util.DB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement; 
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class TorneoDAO {
    
  public List<Torneo> listar() throws Exception {
    List<Torneo> out=new ArrayList<>(); 
    String sql="SELECT id,nombre,tipo,fecha,categoria FROM Torneo ORDER BY fecha";
    try(Connection c=DB.getConnection();
        PreparedStatement ps=c.prepareStatement(sql);
        ResultSet rs=ps.executeQuery()){
      while(rs.next()) out.add(new Torneo(
              rs.getInt("id"),
              rs.getString("nombre"),
              rs.getString("tipo"),
              rs.getDate("fecha").toLocalDate(),
              rs.getString("categoria")
      ));
    } return out;
  }
  public int crear(Torneo t) throws Exception {
    String sql="INSERT INTO Torneo(nombre,tipo,fecha,categoria) VALUES (?,?,?,?)";
    try(Connection c=DB.getConnection(); 
      PreparedStatement ps=c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
      ps.setString(1,t.getNombre());
      ps.setString(2,t.getTipo());
      ps.setDate(3,Date.valueOf(t.getFecha()));
      ps.setString(4,t.getCategoria());
      
      ps.executeUpdate();
      try(ResultSet keys=ps.getGeneratedKeys()){ return keys.next()?keys.getInt(1):0; }
    }
  }
  public boolean eliminar(int torneoId) throws Exception {
    String sql="DELETE FROM Torneo WHERE id=?";
    try(Connection c=DB.getConnection();
        PreparedStatement ps=c.prepareStatement(sql)){
        ps.setInt(1,torneoId);
        return ps.executeUpdate()>0; 
    }
  }
  public boolean existe(int torneoId) throws Exception {
    String sql="SELECT 1 FROM Torneo WHERE id=?"; 
    try(Connection c=DB.getConnection();
        PreparedStatement ps=c.prepareStatement(sql)){
        ps.setInt(1,torneoId);
        try(ResultSet rs=ps.executeQuery()){
            return rs.next(); 
        }
    }
  }
}

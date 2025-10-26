package com.imperiopadel.util;
import java.sql.*; import java.util.Properties; import java.io.InputStream;
public class DB {
  private static Connection conn;
  public static Connection getConnection() throws Exception {
    if (conn!=null && !conn.isClosed()) return conn;
    Properties p=new Properties();
    try(InputStream in=DB.class.getClassLoader().getResourceAsStream("db.properties")){
      if(in==null) throw new RuntimeException("No se encontró db.properties");
      p.load(in);
    }
    conn=DriverManager.getConnection(p.getProperty("db.url"), p.getProperty("db.user"), p.getProperty("db.password"));
    return conn;
  }
}

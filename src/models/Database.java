package models;

import java.sql.*;

public class Database {
  protected Connection conn;
  protected PreparedStatement stmt;
  private String user, pass, host, name, t_name;

  public Database(String u, String p, String h, String n) {
    user = u;
    pass = p;
    host = h;
    name = n;

    try {
      conn = DriverManager.getConnection(
        "jdbc:mysql://" + host + ": 3306/" + name,
        user,
        pass
      );
    } catch(SQLException e) {
      throw new RuntimeException(e);
    }
  }

  public ResultSet executeSelect() {
    try {
      return stmt.executeQuery();
    } catch(SQLException e) {
      throw new RuntimeException(e);
    }
  }

  public int executeManip() {
    try {
      return stmt.executeUpdate();
    } catch(SQLException e) {
      throw new RuntimeException(e);
    }
  }

  public Statement getStmt() {
    return stmt;
  }

  protected void setTName(String tn) {
    t_name = tn;
  }
  protected String getTName() {
    return t_name;
  }
}

package models;

import java.sql.*;

public class Achievements extends Database {
  public Achievements() {
    super("root", "", "localhost", "dbecowarrior");

    setTName("tachievement");
  }

  public ResultSet getAll() {
    try {
      stmt = conn.prepareStatement("SELECT * FROM " + getTName() + " ORDER BY achievement DESC");

      return executeSelect();
    } catch(SQLException e) {
      throw new RuntimeException(e);
    }
  }
  
  public ResultSet getOne(String un) {
    try {
      stmt = conn.prepareStatement("SELECT * FROM " + getTName() + " WHERE `username` = ?");
      
      stmt.setString(1, un);

      return executeSelect();
    } catch(SQLException e) {
      throw new RuntimeException(e);
    }
  }

  public Integer getAll(String un) {
    try (PreparedStatement query = conn.prepareStatement(
        "SELECT achievement FROM " + getTName() + " WHERE `username` = ?")) {
      query.setString(1, un);
      try (ResultSet rs = query.executeQuery()) {
        if(!rs.next()) {
          return null;
        }
        int achievement = rs.getInt("achievement");
        return rs.wasNull() ? 0 : achievement;
      }
    } catch(SQLException e) {
      throw new RuntimeException(e);
    }
  }

  public int create(String un, int sd, int sf, int sa) {
    try {
      stmt = conn.prepareStatement("INSERT INTO " + getTName() + "(`username`, destroyer, fire, achievement) VALUES (?, ?, ?, ?)");

      stmt.setString(1, un);
      stmt.setInt(2, sd);
      stmt.setInt(3, sf);
      stmt.setInt(4, sa);

      return executeManip();
    } catch(SQLException e) {
      throw new RuntimeException(e);
    }
  }

  public int update(String un, int sf, int sd, int sa) {
    try {
      stmt = conn.prepareStatement("UPDATE " + getTName() + " SET destroyer = ?, fire = ?, achievement = ? WHERE `username` = ?");
    
      stmt.setInt(1, sd);
      stmt.setInt(2, sf);
      stmt.setInt(3, sa);
      stmt.setString(4, un);

      return executeManip();
    } catch(SQLException e) {
      throw new RuntimeException(e);
    }
  }
}

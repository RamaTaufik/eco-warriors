package models;

import java.sql.*;

public class Achievements extends Database {
  public Achievements() {
    super("root", "", "localhost", "db_eco_war");

    setTName("t_achievements");
  }

  public ResultSet getAll() {
    try {
      stmt = conn.prepareStatement("SELECT * FROM " + getTName());

      return executeSelect();
    } catch(SQLException e) {
      throw new RuntimeException(e);
    }
  }

  public int create(String un, int sf, int sd, int st, int sa) {
    try {
      stmt = conn.prepareStatement("INSERT INTO " + getTName() + "(`username`, score_fire, score_destroyer, score_time, score_achievement) VALUES (?, ?, ?, ?, ?)");

      stmt.setString(1, un);
      stmt.setInt(2, sf);
      stmt.setInt(3, sd);
      stmt.setInt(4, st);
      stmt.setInt(5, sa);

      return executeManip();
    } catch(SQLException e) {
      throw new RuntimeException(e);
    }
  }

  public int update(int id, int sf, int sd, int st, int sa) {
    try {
      stmt = conn.prepareStatement("UPDATE " + getTName() + " SET score_fire = ?, score_destroyer = ?, score_time = ?, score_achievement = ? WHERE id = ?");
    
      stmt.setInt(1, sf);
      stmt.setInt(2, sd);
      stmt.setInt(3, st);
      stmt.setInt(4, sa);
      stmt.setInt(5, id);

      return executeManip();
    } catch(SQLException e) {
      throw new RuntimeException(e);
    }
  }
}

package models;

import java.sql.*;

public class Achievements extends Database {
  public Achievements() {
    super("root", "", "localhost", "db_eco_war");

    setTName("t_achievements");
  }

  public int getMaxId() {
    try {
      stmt = conn.prepareStatement("SELECT max(id) FROM " + getTName());
      ResultSet res = executeSelect();

      if(res.next()) {
        return res.getInt(1);
      }
    } catch(SQLException e) {
      throw new RuntimeException(e);
    }

    return 0;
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
      int id = getMaxId() + 1;
      stmt = conn.prepareStatement("INSERT INTO " + getTName() + "(id, `username`, score_fire, score_destroyer, score_time, score_achievement) VALUES (?, ?, ?, ?, ?, ?)");

      stmt.setInt(1, id);
      stmt.setString(2, un);
      stmt.setInt(3, sf);
      stmt.setInt(4, sd);
      stmt.setInt(5, st);
      stmt.setInt(6, sa);

      executeManip();

      return id;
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

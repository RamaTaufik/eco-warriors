package views;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;

public class Menu extends View {
  private JTable table_achievement;
  private JTextField input_username;
  private JButton button_play, button_quit;
  // Status 1 => tombol Play ditekan, -1 => tombol Quit ditekan
  // private int status = 0; 

  public Menu(ResultSet rs, int width, int height) {
    status = 0;
    setPreferredSize(new Dimension(width, height));
    setLayout(new BorderLayout());
    setBorder(BorderFactory.createEmptyBorder(height / 16, width / 5, height / 16, width / 5));
    table_achievement = new JTable(setTable(rs));

    int temp_w = ((width / 5) * 3) / 10;
    TableColumnModel col_model = table_achievement.getColumnModel();
    col_model.getColumn(0).setPreferredWidth(temp_w);
    col_model.getColumn(1).setPreferredWidth(temp_w * 3);
    col_model.getColumn(2).setPreferredWidth(temp_w * 2);
    col_model.getColumn(3).setPreferredWidth(temp_w * 2);
    col_model.getColumn(4).setPreferredWidth(temp_w * 2);
    table_achievement.setColumnModel(col_model);

    JScrollPane scroll_pane = new JScrollPane(table_achievement);

    this.add(setInputs(), BorderLayout.CENTER);
    this.add(scroll_pane, BorderLayout.SOUTH);
  }

  public final DefaultTableModel setTable(ResultSet rs) {
    Object[] cols = {"No", "Username", "Destroyer Killed", "Fire Extinguished", "Score"};
    // Ada tambahan override function disini agar tabel tidak dapat diubah langsung oleh user ketika ditekan salah satu cell-nya
    DefaultTableModel temp = new DefaultTableModel(null, cols) {
      @Override
      public boolean isCellEditable(int row, int column) {
        return false;
      }
    };

    try {
      int i = 0;

      // Loop untuk menampilkan menyusun tiap record data menjadi baris tabel
      while(rs.next()) {
        Object[] row = new Object[6];

        row[0] = i + 1;
        row[1] = rs.getString("username");
        row[2] = rs.getString("destroyer");
        row[3] = rs.getString("fire");
        row[4] = rs.getString("achievement");
        temp.addRow(row);

        i++;
      }
    } catch(SQLException e) {
      throw new RuntimeException(e);
    }

    return temp;
  }

  public final JPanel setInputs() {
    JPanel temp_panel = new JPanel();

    input_username = new JTextField("Input username...");
    temp_panel.add(input_username);
    button_play = new JButton("PLAY");
    button_play.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        status = 1;
      }
    });
    temp_panel.add(button_play);
    button_quit = new JButton("QUIT");
    button_quit.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        status = -1;
      }
    });
    temp_panel.add(button_quit);

    return temp_panel;
  }

  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    // draw(g);
  }
}
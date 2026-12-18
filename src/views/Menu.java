package views;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.net.URL;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;

public class Menu extends View {
  private JTable table_achievement;
  private JTextField input_username;
  private JButton button_play, button_quit;
  private JLabel label_username, img_icon;
  private int f_w, f_h;
  private Image img_bg;
  // Status 1 => tombol Play ditekan, -1 => tombol Quit ditekan

  public Menu(ResultSet rs, int width, int height) {
    status = 0;
    f_w = width;
    f_h = height;
    
    try {
      img_bg = ImageIO.read(new File("src/assets/BackgroundMenu.png"));
    } catch(IOException e) {
      e.printStackTrace();
    }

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
    scroll_pane.setPreferredSize(new Dimension(f_w / 2, f_h / 5));
    JPanel table_container = new JPanel(new FlowLayout(FlowLayout.CENTER));
    table_container.setOpaque(false);
    table_container.add(scroll_pane);

    URL icon_url = getClass().getResource("/assets/Icon.png");
    ImageIcon original_icon = new ImageIcon(icon_url);
    int icon_width = width / 3;
    int icon_height = icon_width * original_icon.getIconHeight() / original_icon.getIconWidth();
    Image scaled_image = original_icon.getImage().getScaledInstance(
      icon_width, icon_height, Image.SCALE_SMOOTH);
    ImageIcon icon = new ImageIcon(scaled_image);
    img_icon = new JLabel(icon);

    this.add(img_icon, BorderLayout.NORTH);
    this.add(table_container, BorderLayout.CENTER);
    this.add(setInputs(), BorderLayout.SOUTH);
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

    temp_panel.setOpaque(false);

    label_username = new JLabel("Username: ");
    label_username.setForeground(Color.white);
    label_username.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
    temp_panel.add(label_username);

    input_username = new JTextField();
    input_username.setPreferredSize(new Dimension(150, 30));
    input_username.setToolTipText("Input Username");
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

  public String getUsername() {
    return input_username.getText().trim().isEmpty()? "#@$%_UNKNOWN": input_username.getText().trim();
  }

  public void draw(Graphics g) {
    g.drawImage(img_bg, 0, 0, f_w, f_h, null);
    
    Graphics2D g2 = (Graphics2D)g.create();

    g2.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
    g2.setColor(Color.white);
    g2.drawString("All music credit goes to Toby Fox", 20, f_h - 10);
    g2.dispose();
  }

  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    draw(g);
  }
}
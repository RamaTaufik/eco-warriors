package views;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Game extends View {
  // Status 1 => permainan sedang berjalan, 0 => pause, -1 => game over
  // private int status = 0; 

  public Game(int width, int height) {
    setPreferredSize(new Dimension(width, height));
    status = 1;
  }

  public void draw(Graphics g) {
    g.setColor(Color.red);
    g.fillRect(0, 0, 50, 50);

    g.setColor(Color.blue);
    g.fillRect((getWidth() - 50), (getHeight() - 50), 50, 50);

    g.setColor(Color.black);
    g.setFont(new Font("Monospaced", Font.BOLD, 30));
    g.drawString(getWidth() + " and " + getHeight(), 30, (getHeight() / 2) - 65);
  }

  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    draw(g);
  }
}

package views;

import java.awt.*;
import java.util.ArrayList;

public class Game extends View {
  private ArrayList<Sprite> sprts; // menyimpan semua sprite objek dan karakter
  private ArrayList<ArrayList<double[]>> sprt_poss; // menyimpan posisi semua objek dan karakter
  // Mengapa dipisah? Karena banyak objek punya sprite yang sama sehingga sprite cuma perlu disimpan
  // sesuai jumlah gambar saja, sedangkan masing-masing objek memiliki posisi yang berbeda-beda sehingga
  // hanya perlu disimpan posisi-nya saja

  // Di view ini, Status 1 => permainan sedang berjalan, 0 => pause, -1 => game over
  // private int status = 0; 

  public Game(int width, int height, ArrayList<Sprite> sprites) {
    setPreferredSize(new Dimension(width, height));
    status = 1;

    sprts = sprites;
    sprt_poss = new ArrayList<ArrayList<double[]>>();
  }

  public void setSprtPoss(ArrayList<ArrayList<double[]>> sprite_pos) {
    sprt_poss = sprite_pos;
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

  public void drawSprts(Graphics g) {
    if(!sprts.isEmpty()) {
      int i = 0;

      for(ArrayList<double[]> s_pos : sprt_poss) {
        for(double[] pos : s_pos) {
          g.drawImage(sprts.get(i).getImg(), (int)pos[0], (int)pos[1], sprts.get(i).getW(), sprts.get(i).getH(), null);
        }

        i++;
      }
    }
  }

  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    draw(g);
    drawSprts(g);
  }
}

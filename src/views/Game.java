package views;

import java.awt.*;
import java.util.ArrayList;

public class Game extends View {
  private Sprite bg;
  private ArrayList<Sprite> objs, sprts; // menyimpan semua sprite objek dan karakter
  private ArrayList<ArrayList<double[]>> obj_poss, sprt_poss; // menyimpan posisi semua objek dan karakter
  // Mengapa dipisah? Karena banyak objek punya sprite yang sama sehingga sprite cuma perlu disimpan
  // sesuai jumlah gambar saja, sedangkan masing-masing objek memiliki posisi yang berbeda-beda sehingga
  // hanya perlu disimpan posisi-nya saja

  // Di view ini, Status 1 => permainan sedang berjalan, 0 => pause, -1 => game over
  // private int status = 0; 

  public Game(int width, int height, ArrayList<Sprite> objects, ArrayList<Sprite> sprites) {
    setPreferredSize(new Dimension(width, height));
    status = 1;

    objs = objects;
    sprts = sprites;
    obj_poss = new ArrayList<ArrayList<double[]>>();
    sprt_poss = new ArrayList<ArrayList<double[]>>();
    bg = new Sprite(width, height, "Background.png");
  }
  
  public void setObjPoss(ArrayList<ArrayList<double[]>> object_pos) {
    obj_poss = object_pos;
  }

  public void setSprtPoss(ArrayList<ArrayList<double[]>> sprite_pos) {
    sprt_poss = sprite_pos;
  }

  public void draw(Graphics g) {
    // g.setColor(Color.red);
    // g.fillRect(0, 0, 50, 50);

    // g.setColor(Color.blue);
    // g.fillRect((getWidth() - 50), (getHeight() - 50), 50, 50);

    // g.setColor(Color.black);
    // g.setFont(new Font("Monospaced", Font.BOLD, 30));
    // g.drawString(getWidth() + " and " + getHeight(), 30, (getHeight() / 2) - 65);
    g.drawImage(bg.getImg(), 0, 0, bg.getW(), bg.getH(), null);
  }

  public void drawSprts(Graphics g) {
    if(!sprts.isEmpty()) {
      int i = 0;

      for(ArrayList<double[]> s_pos : sprt_poss) {
        for(double[] pos : s_pos) {
          g.drawImage(sprts.get(i).getImg(), (int)pos[0] - (sprts.get(i).getW() / 2), (int)pos[1] - (sprts.get(i).getH() / 2), sprts.get(i).getW(), sprts.get(i).getH(), null);
        }

        i++;
      }
    }
  }
  
  public void drawObjs(Graphics g) {
    if(!objs.isEmpty()) {
      int i = 0;

      for(ArrayList<double[]> o_pos : obj_poss) {
        for(double[] pos : o_pos) {
          g.drawImage(objs.get(i).getImg(), (int)pos[0] - (objs.get(i).getW() / 2), (int)pos[1] - (objs.get(i).getH() / 2), objs.get(i).getW(), objs.get(i).getH(), null);
        }

        i++;
      }
    }
  }

  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    draw(g);
    drawObjs(g);
    drawSprts(g);
  }
}

package views;

import java.awt.*;
import java.util.ArrayList;

public class Game extends View {
  private Sprite bg;
  private Sprite alien_sprt;
  private Sprite dead_sprt;
  private ArrayList<Sprite> objs, sprts; // menyimpan semua sprite objek dan karakter
  private ArrayList<ArrayList<double[]>> obj_poss, sprt_poss; // menyimpan posisi semua objek dan karakter
  private ArrayList<double[]> beams;
  private ArrayList<double[]> alien_poss, alien_beams;
  private int f_w, f_h, sc_fire, sc_destroy, sc_total;
  private boolean new_best;
  // Mengapa dipisah? Karena banyak objek punya sprite yang sama sehingga sprite cuma perlu disimpan
  // sesuai jumlah gambar saja, sedangkan masing-masing objek memiliki posisi yang berbeda-beda sehingga
  // hanya perlu disimpan posisi-nya saja

  // Di view ini, Status 1 => permainan sedang berjalan, 0 => pause, -1 => game over
  // private int status = 0; 

  public Game(int width, int height, ArrayList<Sprite> objects, ArrayList<Sprite> sprites) {
    setPreferredSize(new Dimension(width, height));
    status = 1;
    f_w = width;
    f_h = height;

    objs = objects;
    sprts = sprites;
    obj_poss = new ArrayList<ArrayList<double[]>>();
    sprt_poss = new ArrayList<ArrayList<double[]>>();
    beams = new ArrayList<double[]>();
    alien_poss = new ArrayList<double[]>();
    alien_beams = new ArrayList<double[]>();
    bg = new Sprite(width, height, "Background.png");
    dead_sprt = new Sprite(sprites.get(0).getW(), sprites.get(0).getH(),
      "CharAstronautDead.png");
    sc_fire = 0;
    sc_destroy = 0;
    sc_total = 0;
  }
  
  public void setObjPoss(ArrayList<ArrayList<double[]>> object_pos) {
    obj_poss = object_pos;
  }

  public void setSprtPoss(ArrayList<ArrayList<double[]>> sprite_pos) {
    sprt_poss = sprite_pos;
  }

  public void setBeams(ArrayList<double[]> beam_data) {
    beams = beam_data;
  }

  public void setAliens(Sprite sprite, ArrayList<double[]> positions) {
    alien_sprt = sprite;
    alien_poss = positions;
  }

  public void setAlienBeams(ArrayList<double[]> beams) {
    alien_beams = beams;
  }

  public void setGameOver() {
    status = -1;
  }

  public void setScore(int fire, int destroyer, int total) {
    sc_fire = fire;
    sc_destroy = destroyer;
    sc_total = total;
  }

  public void setNewBest() {
    new_best = true;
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

  public void drawBeams(Graphics g) {
    drawPulsatingBeams(g, beams, 63, 191, 63);
  }

  public void drawAlienBeams(Graphics g) {
    drawPulsatingBeams(g, alien_beams, 191, 63, 63);
  }

  private void drawPulsatingBeams(Graphics g, ArrayList<double[]> beams,
      int red, int green, int blue) {
    if(beams.isEmpty()) {
      return;
    }

    Color beam_color;
    Graphics2D g2 = (Graphics2D)g.create();
    g2.setStroke(new BasicStroke(6, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

    for(double[] beam : beams) {
      int pulse = (int)beam[4];
      beam_color = new Color(
        red + pulse,
        green + pulse,
        blue + pulse
      );

      g2.setColor(beam_color);
      g2.drawLine((int)beam[0], (int)beam[1], (int)beam[2], (int)beam[3]);
    }

    g2.dispose();
  }

  public void drawAliens(Graphics g) {
    if(alien_sprt == null) {
      return;
    }

    for(double[] pos : alien_poss) {
      int pos_x = (int)pos[0] - (alien_sprt.getW() / 2);
      int pos_y = (int)pos[1] - (alien_sprt.getH() / 2);

      g.drawImage(alien_sprt.getImg(), pos_x, pos_y, alien_sprt.getW(), alien_sprt.getH(), null);
      if(pos[2] < 1.0) {
        drawBar(g, pos_x, pos_y + alien_sprt.getH() + 5, alien_sprt.getW(), 10, pos[2]);
      }
    }
  }

  public void drawSprts(Graphics g) {
    if(!sprts.isEmpty()) {
      int i = 0;

      for(ArrayList<double[]> s_pos : sprt_poss) {
        for(double[] pos : s_pos) {
          Sprite sprite = pos[6] > 0 ? dead_sprt : sprts.get(i);
          int pos_x = (int)pos[0] - (sprite.getW() / 2);
          int pos_y = (int)pos[1] - (sprite.getH() / 2);

          g.drawImage(sprite.getImg(), pos_x, pos_y, sprite.getW(), sprite.getH(), null);
          if(pos[5] < 1.0) {
            drawBar(g, pos_x, pos_y + sprite.getH() + 5, sprite.getW(), 10, pos[5]);
          }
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
          int pos_x = (int)pos[0] - (objs.get(i).getW() / 2);
          int pos_y = (int)pos[1] - (objs.get(i).getH() / 2);

          g.drawImage(objs.get(i).getImg(), pos_x, pos_y, objs.get(i).getW(), objs.get(i).getH(), null);
          if(pos[2] < 1.0) {
            this.drawBar(g, pos_x, pos_y + objs.get(i).getH() + 5, objs.get(i).getW(), 10, pos[2]);
          }
        }

        i++;
      }
    }
  }
  
  public void drawBar(Graphics g, int x, int y, int w, int h, double percentage) {
    int offset = 2;

    g.setColor(Color.darkGray);
    g.fillRect(x, y, w, h);
    g.setColor(Color.lightGray);
    g.fillRect(x + offset, y + offset, w - (offset * 2), h - (offset * 2));
    g.setColor(Color.red);
    g.fillRect(x + offset, y + offset, Math.max(0, (int)((w - (offset * 2)) * percentage)), h - (offset * 2));
  }

  public void drawScores(Graphics g) {
    Graphics2D g2 = (Graphics2D)g.create();

    g2.setColor(new Color(0, 0, 0, 160));
    g2.fillRect(0, f_h - 90, 280, 90);
    g2.setFont(new Font(Font.MONOSPACED, Font.BOLD, 16));
    g2.setColor(Color.white);
    g2.drawString("'Fire' Extinguished : " + sc_fire, 20, f_h - 60);
    g2.drawString("Destroyer Killed    : " + sc_destroy, 20, f_h - 40);
    g2.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
    g2.drawString("ACHIEVEMENT : " + sc_total, 20, f_h - 16);
    g2.dispose();
  }

  public void drawGameOver(Graphics g) {
    Graphics2D g2 = (Graphics2D)g.create();

    g2.setColor(new Color(0, 0, 0, 160));
    g2.fillRect(0, 0, getWidth(), getHeight());
    g2.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 48));
    g2.setColor(Color.white);
    g2.drawString("GAME OVER", f_w / 5, f_h / 3);
    g2.setFont(new Font(Font.MONOSPACED, Font.BOLD, 28));
    g2.drawString("'Fire' Extinguished : " + sc_fire, f_w / 5, (f_h / 3) + 36);
    g2.drawString("Destroyer Killed    : " + sc_destroy, f_w / 5, (f_h / 3) + 64);
    g2.setFont(new Font(Font.MONOSPACED, Font.BOLD, 40));
    g2.drawString("ACHIEVEMENT : " + sc_total + (new_best ? " (NEW BEST)" : ""),
      f_w / 5, (f_h / 3) + 104);
    g2.setColor(Color.lightGray);
    g2.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 30));
    g2.drawString("PRESS SPACE TO GO BACK", f_w / 5, (f_h / 3) * 2);
    g2.dispose();
  }

  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    draw(g);
    drawObjs(g);
    drawBeams(g);
    drawAlienBeams(g);
    drawAliens(g);
    drawSprts(g);
    drawScores(g);
    if(status == -1) {
      drawGameOver(g);
    }
  }
}

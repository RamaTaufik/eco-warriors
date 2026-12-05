package views;

import java.awt.*;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Sprite {
  private int w, h;
  private String img_name;
  private Image img;

  public Sprite(int width, int height, String image_name) {
    w = width;
    h = height;
    img_name = image_name;

    try {
      img = ImageIO.read(new File("src/assets/" + image_name));
    } catch(IOException e) {
      e.printStackTrace();
    }
  }

  public void setW(int width) {
    w = width;
  }
  public int getW() {
    return w;
  }
  
  public void setH(int height) {
    h = height;
  }
  public int getH() {
    return h;
  }

  public Image getImg() {
    return img;
  }

  public String getImgName() {
    return img_name;
  }
}
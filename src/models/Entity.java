package models;

public class Entity {
  protected int w, h, max_hp, hp;
  protected double x, y;

  public Entity(double pos_x, double pos_y, int width, int height, int health) {
    x = pos_x;
    y = pos_y;
    w = width;
    h = height;
    max_hp = health;
    hp = max_hp;
  }

  public void setX(double pos_x) {
    x = pos_x;
  }
  public double getX() {
    return x;
  }
  
  public void setY(double pos_y) {
    y = pos_y;
  }
  public double getY() {
    return y;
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
  
  public int getHP() {
    return hp;
  }
  
  public int getMaxHP() {
    return max_hp;
  }

  public void heal(int amount) {
    if(amount > 0) {
      hp = Math.min(max_hp, hp + amount);
    }
  }

  public void takeDamage(int amount) {
    if(amount > 0) {
      hp = Math.max(0, hp - amount);
    }
  }

  // Fungsi untuk menghitung Straight Line Distance
  public double getSLD(double target_x, double target_y) {
    return Math.sqrt(Math.pow(target_x - x, 2) + Math.pow(target_y - y, 2));
  }

  // Fungsi untuk mendapatkan arah entitas menuju target
  public double[] getDir(double target_x, double target_y) {
    double[] dir = new double[2];
    double dist = getSLD(target_x, target_y);

    dir[0] = (target_x - x) / dist;
    dir[1] = (target_y - y) / dist;

    return dir;
  }

  // Cek apakah menyentuh suatu entitas lain
  public boolean isColliding(int start_x, int start_y, int target_w, int target_h) {
    int end_x = start_x + target_w, end_y = start_y + target_h;

    return (x + w > start_x && x < end_x) && (y + h > start_y && y < end_y);
  }
  public boolean isColliding(int start_x, int start_y, int target_w, int target_h, int damage) {
    if(isColliding(start_x, start_y, target_w, target_h)) {
      takeDamage(damage);

      return true;
    }

    return false;
  }
}

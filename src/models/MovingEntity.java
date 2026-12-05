package models;

public class MovingEntity extends Entity {
  private int spd;

  public MovingEntity(int x, int y, int width, int height, int health, int speed) {
    super(x, y, width, height, health);
    spd = speed;
  }

  public int moveUntil(double target_x, double target_y, int radius) {
    double[] dir = this.getDir(target_x, target_y);
    
    x += dir[0] * spd;
    y += dir[1] * spd;

    if(this.getSLD(target_x, target_y) <= radius) {
      return 1;
    }
    
    return 0;
  }

  public void setSpd(int speed) {
    spd = speed;
  }
  public int getSpd() {
    return spd;
  }
}

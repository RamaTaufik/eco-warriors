package models;

public class MovingEntity extends Entity {
  private int spd;

  public MovingEntity(int x, int y, int width, int height, int health, int speed) {
    super(x, y, width, height, health);
    spd = speed;
  }

  public int moveUntil(double target_x, double target_y, int radius) {
    double distance = this.getSLD(target_x, target_y);
    if(distance <= radius) {
      return 1;
    }

    if(distance > 0 && spd > 0) {
      double step = Math.min(spd, distance - radius);
      x += ((target_x - x) / distance) * step;
      y += ((target_y - y) / distance) * step;
    }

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

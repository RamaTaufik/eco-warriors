package models;

public class MovingEntity extends Entity {
  private int spd;
  // Flag is_death terlihat redundan karena kematian bisa dicek sesimpel hp == 0, namun ini sebenernya 
  // diperlukan karena ada sistem dimana astronaut bisa di-revive setelah tewas, namun astronaut yang
  // sudah mati hanya bisa hidup kembali setelah HP-nya kembali penuh, yang artinya walau setengah HP
  // belum bisa hidup lagi. Jika hanya melakukan cek hp == 0, mayat setengah HP tersebut akan terhitung
  // hidup sehingga perlu flag tambahan
  private boolean is_death;

  public MovingEntity(int x, int y, int width, int height, int health, int speed) {
    super(x, y, width, height, health);
    spd = speed;
  }

  public boolean isDeath() {
    return is_death;
  }

  @Override
  public void takeDamage(int amount) {
    super.takeDamage(amount);
    if(hp == 0) {
      is_death = true;
    }
  }

  @Override
  public void heal(int amount) {
    super.heal(amount);
    if(is_death && hp == max_hp) {
      is_death = false;
    }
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

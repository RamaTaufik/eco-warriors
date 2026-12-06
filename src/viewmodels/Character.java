package viewmodels;

import java.util.ArrayList;
import models.MovingEntity;
import views.Sprite;

// Character merupakan hubungan antara model MovingEntity dan view Sprite, merupakan objek yang bergerak
public class Character {
  private ArrayList<ArrayList<MovingEntity>> entities;
  private ArrayList<Sprite> sprts;
  private ArrayList<ArrayList<double[]>> entity_poss;

  public Character() {
    entities = new ArrayList<ArrayList<MovingEntity>>();
    sprts = new ArrayList<Sprite>();
    entity_poss = new ArrayList<ArrayList<double[]>>();
  }

  public void add(int pos_x, int pos_y, int width, int height, int health, int speed, String image_name) {
    MovingEntity entity = new MovingEntity(pos_x, pos_y, width, height, health, speed);
    Sprite sprt = new Sprite(width, height, image_name);
    int i = 0;

    while(i < sprts.size() && !image_name.equals(sprts.get(i).getImgName())) {
      i++;
    }

    if(sprts.size() == 0 || i >= sprts.size()) {
      sprts.add(sprt);
      entities.add(new ArrayList<MovingEntity>());
      entity_poss.add(new ArrayList<double[]>());
    }
    entities.get(i).add(entity);

    entity_poss.get(i).add(new double[5]);
    entity_poss.get(i).get(entity_poss.get(i).size() - 1)[0] = pos_x;
    entity_poss.get(i).get(entity_poss.get(i).size() - 1)[1] = pos_y;
    entity_poss.get(i).get(entity_poss.get(i).size() - 1)[2] = 0;
  }

  public ArrayList<Sprite> getSprts() {
    return sprts;
  }

  public ArrayList<ArrayList<double[]>> getEntityPoss() {
    return entity_poss;
  }

  public void setTarget(int char_idx, int target_x, int target_y) {
    if(char_idx < entity_poss.size()) {
      int i = 0;

      if(char_idx == 0) {
        while(i < 4 && entity_poss.get(i).get(0)[2] != 0) {
          i++;
        }

        if(i < 4) {
          entity_poss.get(i).get(0)[2] = 1;
          entity_poss.get(i).get(0)[3] = target_x;
          entity_poss.get(i).get(0)[4] = target_y;
        }
      } else {
        while(i < entity_poss.get(char_idx).size() && entity_poss.get(char_idx).get(i)[2] != 0) {
          i++;
        }

        if(i < entity_poss.get(char_idx).size()) {
          entity_poss.get(char_idx).get(i)[2] = 1;
          entity_poss.get(char_idx).get(i)[3] = target_x;
          entity_poss.get(char_idx).get(i)[4] = target_y;
        }
      }

    }
  }

  public void move() {
    int i = 0, j = 0;

    for(ArrayList<double[]> entity : entity_poss) {
      j = 0;

      for(double[] pos : entity) {
        if(pos[2] == 1) {
          double target_x = entity_poss.get(i).get(j)[3];
          double target_y = entity_poss.get(i).get(j)[4];

          int res = entities.get(i).get(j).moveUntil(target_x, target_y, 50);
          entity_poss.get(i).get(j)[0] = entities.get(i).get(j).getX();
          entity_poss.get(i).get(j)[1] = entities.get(i).get(j).getY();

          if(res == 1) entity_poss.get(i).get(j)[2] = 0;
        }

        j++;
      }

      i++;
    }
  }
}

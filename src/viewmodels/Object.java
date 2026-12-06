package viewmodels;

import java.util.ArrayList;
import models.Entity;
import views.Sprite;

// Object merupakan hubungan antara model Entity dan view Sprite, yang menghasilkan objek yang dapat
// diinteraksikan, namun tidak bergerak
public class Object {
  private ArrayList<ArrayList<Entity>> entities;
  private ArrayList<Sprite> sprts;
  private ArrayList<ArrayList<double[]>> entity_poss;

  public Object() {
    entities = new ArrayList<ArrayList<Entity>>();
    sprts = new ArrayList<Sprite>();
    entity_poss = new ArrayList<ArrayList<double[]>>();
  }

  public void add(int pos_x, int pos_y, int width, int height, int health, String image_name) {
    Entity entity = new Entity(pos_x, pos_y, width, height, health);
    Sprite sprt = new Sprite(width, height, image_name);
    int i = 0;

    while(i < sprts.size() && !image_name.equals(sprts.get(i).getImgName())) {
      i++;
    }

    if(sprts.size() == 0 || i >= sprts.size()) {
      sprts.add(sprt);
      entities.add(new ArrayList<Entity>());
      entity_poss.add(new ArrayList<double[]>());
    }
    entities.get(i).add(entity);

    entity_poss.get(i).add(new double[2]);
    entity_poss.get(i).get(entity_poss.get(i).size() - 1)[0] = pos_x;
    entity_poss.get(i).get(entity_poss.get(i).size() - 1)[1] = pos_y;
  }

  public ArrayList<Sprite> getSprts() {
    return sprts;
  }

  public ArrayList<ArrayList<double[]>> getEntityPoss() {
    return entity_poss;
  }
}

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

    entity_poss.get(i).add(new double[3]);
    entity_poss.get(i).get(entity_poss.get(i).size() - 1)[0] = pos_x;
    entity_poss.get(i).get(entity_poss.get(i).size() - 1)[1] = pos_y;
    entity_poss.get(i).get(entity_poss.get(i).size() - 1)[2] = getHealthPercentage(entity);
  }

  public ArrayList<Sprite> getSprts() {
    return sprts;
  }

  public ArrayList<Entity> getSolarPanels() {
    ArrayList<Entity> solar_panels = new ArrayList<Entity>();

    for(int i = 0; i < sprts.size(); i++) {
      if("ObjSolarPanel.png".equals(sprts.get(i).getImgName())) {
        solar_panels.addAll(entities.get(i));
      }
    }

    return solar_panels;
  }

  public ArrayList<ArrayList<double[]>> getEntityPoss() {
    for(int i = 0; i < entity_poss.size(); i++) {
      for(int j = 0; j < entity_poss.get(i).size(); j++) {
        entity_poss.get(i).get(j)[2] = getHealthPercentage(entities.get(i).get(j));
      }
    }

    return entity_poss;
  }
  
  private double getHealthPercentage(Entity entity) {
    return entity.getMaxHP() > 0 ? (double)entity.getHP() / entity.getMaxHP() : 0;
  }

  public Entity getRepairableAt(int x, int y) {
    for(int i = 0; i < sprts.size(); i++) {
      if(!"ObjSolarPanel.png".equals(sprts.get(i).getImgName())) {
        continue;
      }

      for(Entity entity : entities.get(i)) {
        boolean containsPoint = Math.abs(entity.getX() - x) <= entity.getW() / 2.0
          && Math.abs(entity.getY() - y) <= entity.getH() / 2.0;
        if(containsPoint && entity.getHP() < entity.getMaxHP()) {
          return entity;
        }
      }
    }

    return null;
  }
}

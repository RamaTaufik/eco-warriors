package viewmodels;

import java.util.ArrayList;
import models.Entity;
import models.MovingEntity;
import views.Sprite;

// Character merupakan hubungan antara model MovingEntity dan view Sprite, merupakan objek yang bergerak
public class Character {
  private ArrayList<ArrayList<MovingEntity>> entities;
  private ArrayList<ArrayList<Entity>> targets;
  private ArrayList<ArrayList<Boolean>> attack_targets;
  private ArrayList<Sprite> sprts;
  private ArrayList<ArrayList<double[]>> entity_poss;
  private static final int MOVE_RADIUS = 50;
  private static final int HEAL_RADIUS = 60;
  private static final int ATTACK_RADIUS = 60;

  public Character() {
    entities = new ArrayList<ArrayList<MovingEntity>>();
    targets = new ArrayList<ArrayList<Entity>>();
    attack_targets = new ArrayList<ArrayList<Boolean>>();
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
      targets.add(new ArrayList<Entity>());
      attack_targets.add(new ArrayList<Boolean>());
      entity_poss.add(new ArrayList<double[]>());
    }
    entities.get(i).add(entity);
    targets.get(i).add(null);
    attack_targets.get(i).add(false);

    // penggunaan indeks entity_poss:
    // 0, 1 -> Posisi entity
    // 2    -> Status, apakah sedang ada target atau tidak
    // 3, 4 -> Posisi target
    // 5    -> Persentase HP (untuk keperluan HP bar)
    // 6    -> Apakah entity mati?
    // Karena view idealnya tidak mengakses model, maka data yang perlu untuk digambar dikirim lewat
    // salah satunya variable poss seperti ini
    entity_poss.get(i).add(new double[7]);
    entity_poss.get(i).get(entity_poss.get(i).size() - 1)[0] = pos_x;
    entity_poss.get(i).get(entity_poss.get(i).size() - 1)[1] = pos_y;
    entity_poss.get(i).get(entity_poss.get(i).size() - 1)[2] = 0;
    entity_poss.get(i).get(entity_poss.get(i).size() - 1)[5] = getHealthPercentage(entity);
    entity_poss.get(i).get(entity_poss.get(i).size() - 1)[6] = entity.isDeath() ? 1 : 0;
  }

  public ArrayList<Sprite> getSprts() {
    return sprts;
  }

  public ArrayList<ArrayList<double[]>> getEntityPoss() {
    for(int i = 0; i < entities.size(); i++) {
      for(int j = 0; j < entities.get(i).size(); j++) {
        MovingEntity entity = entities.get(i).get(j);
        entity_poss.get(i).get(j)[5] = getHealthPercentage(entity);
        entity_poss.get(i).get(j)[6] = entity.isDeath() ? 1 : 0;
      }
    }

    return entity_poss;
  }

  public ArrayList<MovingEntity> getLivingCharacters() {
    ArrayList<MovingEntity> living_characters = new ArrayList<MovingEntity>();

    for(ArrayList<MovingEntity> group : entities) {
      for(MovingEntity entity : group) {
        if(!entity.isDeath()) {
          living_characters.add(entity);
        }
      }
    }

    return living_characters;
  }

  public ArrayList<double[]> getBeams(int pulse) {
    ArrayList<double[]> beams = new ArrayList<double[]>();

    for(int i = 0; i < entities.size(); i++) {
      for(int j = 0; j < entities.get(i).size(); j++) {
        MovingEntity entity = entities.get(i).get(j);
        Entity target = targets.get(i).get(j);
        boolean attacking = attack_targets.get(i).get(j);
        int radius = attacking ? ATTACK_RADIUS : HEAL_RADIUS;
        boolean canBeam = target != null
          && (attacking ? target.getHP() > 0 : target.getHP() < target.getMaxHP());

        if(!entity.isDeath() && canBeam
          && entity.getSLD(target.getX(), target.getY()) <= radius) {
          beams.add(new double[] {entity.getX(), entity.getY(), target.getX(), target.getY(), pulse + j});
        }
      }
    }

    return beams;
  }

  private double getHealthPercentage(MovingEntity entity) {
    return entity.getMaxHP() > 0 ? (double)entity.getHP() / entity.getMaxHP() : 0;
  }

  public void targetAt(int target_x, int target_y, Object objects, AlienSquad aliens) {
    Entity target = aliens.getAlienAt(target_x, target_y);
    boolean attacking = target != null;

    if(target == null) {
      target = objects.getRepairableAt(target_x, target_y);
      if(target == null) {
        target = getDownedCharacterAt(target_x, target_y);
      }
    }

    if(target != null) {
      assignToNextAvailable(target, attacking);
    }
  }

  public void cancelTargetAt(int x, int y) {
    for(int i = 0; i < entities.size(); i++) {
      for(int j = 0; j < entities.get(i).size(); j++) {
        MovingEntity entity = entities.get(i).get(j);
        if(!entity.isDeath() && containsPoint(entity, x, y)) {
          clearTarget(i, j);
          return;
        }
      }
    }
  }

  private void assignToNextAvailable(Entity target, boolean attacking) {
    for(int i = 0; i < entities.size(); i++) {
      for(int j = 0; j < entities.get(i).size(); j++) {
        if(!entities.get(i).get(j).isDeath() && targets.get(i).get(j) == null) {
          targets.get(i).set(j, target);
          attack_targets.get(i).set(j, attacking);
          entity_poss.get(i).get(j)[2] = 1;
          return;
        }
      }
    }
  }

  private void clearTarget(int group, int index) {
    targets.get(group).set(index, null);
    attack_targets.get(group).set(index, false);
    entity_poss.get(group).get(index)[2] = 0;
  }

  private Entity getDownedCharacterAt(int x, int y) {
    for(ArrayList<MovingEntity> group : entities) {
      for(MovingEntity entity : group) {
        if(entity.isDeath() && containsPoint(entity, x, y)) {
          return entity;
        }
      }
    }
    return null;
  }

  private boolean containsPoint(Entity entity, int x, int y) {
    return Math.abs(entity.getX() - x) <= entity.getW() / 2.0
      && Math.abs(entity.getY() - y) <= entity.getH() / 2.0;
  }

  public void move() {
    for(int i = 0; i < entities.size(); i++) {
      for(int j = 0; j < entities.get(i).size(); j++) {
        MovingEntity entity = entities.get(i).get(j);
        Entity target = targets.get(i).get(j);
        double[] pos = entity_poss.get(i).get(j);

        if(entity.isDeath()) {
          clearTarget(i, j);
        } else if(target != null) {
          boolean attacking = attack_targets.get(i).get(j);
          if((attacking && target.getHP() == 0)
            || (!attacking && target.getHP() >= target.getMaxHP())) {
            clearTarget(i, j);
          } else if(entity.getSLD(target.getX(), target.getY())
            <= (attacking ? ATTACK_RADIUS : HEAL_RADIUS)) {
            if(attacking) {
              target.takeDamage(1);
              if(target.getHP() == 0) {
                clearTarget(i, j);
              }
            } else {
              target.heal(1);
            }
          } else {
            entity.moveUntil(target.getX(), target.getY(), MOVE_RADIUS);
          }
        }

        pos[0] = entity.getX();
        pos[1] = entity.getY();
      }
    }
  }
}

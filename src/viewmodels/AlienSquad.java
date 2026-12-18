package viewmodels;

import java.util.ArrayList;
import java.util.Random;
import models.Entity;
import models.MovingEntity;
import views.Sprite;

public class AlienSquad {
  private static final int ALIEN_SIZE = 50;
  private static final int ALIEN_HEALTH = 100;
  private static final int ALIEN_SPEED = 4;
  private static final int MOVE_RADIUS = 50;
  private static final int ATTACK_RADIUS = 60;

  private final ArrayList<MovingEntity> entities;
  private final ArrayList<Entity> targets;
  private final ArrayList<double[]> entity_poss;
  private final ArrayList<double[]> beam_states;
  private final Sprite sprt;
  private final Random random;
  private boolean astronauts_unlocked;

  public AlienSquad() {
    entities = new ArrayList<MovingEntity>();
    targets = new ArrayList<Entity>();
    entity_poss = new ArrayList<double[]>();
    beam_states = new ArrayList<double[]>();
    sprt = new Sprite(ALIEN_SIZE, ALIEN_SIZE, "CharAlien.png");
    random = new Random();
  }

  public void spawnWave(int base_x, int base_y, int count) {
    int[][] offsets = {
      {-50, -25},
      {0, -25},
      {50, -25},
      {-25, 25},
      {25, 25}
    };
    int i = 0;

    while(entities.size() < 10 && i < count) {
      int x = base_x + offsets[i % 5][0];
      int y = base_y + offsets[i % 5][1];
      MovingEntity alien = new MovingEntity(x, y, ALIEN_SIZE, ALIEN_SIZE, ALIEN_HEALTH, ALIEN_SPEED);

      entities.add(alien);
      targets.add(null);
      entity_poss.add(new double[] {x, y, 1});
      beam_states.add(new double[5]);
      i++;
    }
  }

  public int update(Object objects, Character characters) {
    int killed = 0;
    for(int i = entities.size() - 1; i >= 0; i--) {
      if(entities.get(i).getHP() == 0) {
        entities.remove(i);
        targets.remove(i);
        entity_poss.remove(i);
        beam_states.remove(i);
        killed++;
      }
    }

    ArrayList<Entity> solar_panels = objects.getSolarPanels();
    int destroyed_panels = 0;
    for(Entity panel : solar_panels) {
      if(panel.getHP() == 0) {
        destroyed_panels++;
      }
    }

    astronauts_unlocked = destroyed_panels * 2 >= solar_panels.size();

    boolean all_panels_destroyed = destroyed_panels == solar_panels.size();
    ArrayList<MovingEntity> living_characters = characters.getLivingCharacters();

    for(int i = 0; i < entities.size(); i++) {
      MovingEntity alien = entities.get(i);
      Entity target = targets.get(i);

      if(alien.getHP() == 0) {
        targets.set(i, null);
      } else {
        if(target == null || isTargetDead(target)
          || (!astronauts_unlocked && target instanceof MovingEntity)
          || (all_panels_destroyed && isSolarPanel(target, solar_panels))) {
          target = chooseTarget(solar_panels, living_characters, all_panels_destroyed);
          targets.set(i, target);
        }

        if(target != null) {
          if(alien.getSLD(target.getX(), target.getY()) <= ATTACK_RADIUS) {
            target.takeDamage(1);
          } else {
            alien.moveUntil(target.getX(), target.getY(), MOVE_RADIUS);
          }
        }
      }

      double[] pos = entity_poss.get(i);
      pos[0] = alien.getX();
      pos[1] = alien.getY();
      pos[2] = getHealthPercentage(alien);
    }

    return killed;
  }

  private Entity chooseTarget(ArrayList<Entity> solar_panels,
      ArrayList<MovingEntity> living_characters, boolean all_panels_destroyed) {
    ArrayList<Entity> candidates = new ArrayList<Entity>();

    if(!all_panels_destroyed) {
      for(Entity panel : solar_panels) {
        if(panel.getHP() > 0) {
          candidates.add(panel);
        }
      }
    }

    if(astronauts_unlocked) {
      for(MovingEntity character : living_characters) {
        if(!character.isDeath()) {
          candidates.add(character);
        }
      }
    }

    if(candidates.isEmpty()) {
      return null;
    }
    return candidates.get(random.nextInt(candidates.size()));
  }

  private boolean isSolarPanel(Entity target, ArrayList<Entity> solar_panels) {
    for(Entity panel : solar_panels) {
      if(panel == target) {
        return true;
      }
    }
    return false;
  }

  private boolean isTargetDead(Entity target) {
    if(target instanceof MovingEntity) {
      return ((MovingEntity)target).isDeath();
    }
    return target.getHP() == 0;
  }

  public Sprite getSprite() {
    return sprt;
  }

  public Entity getAlienAt(int x, int y) {
    for(MovingEntity alien : entities) {
      if(alien.getHP() > 0
        && Math.abs(alien.getX() - x) <= alien.getW() / 2.0
        && Math.abs(alien.getY() - y) <= alien.getH() / 2.0) {
        return alien;
      }
    }
    return null;
  }

  public boolean isAttacking(Entity target) {
    for(int i = 0; i < entities.size(); i++) {
      MovingEntity alien = entities.get(i);
      if(alien.getHP() > 0 && targets.get(i) == target
        && alien.getSLD(target.getX(), target.getY()) <= ATTACK_RADIUS) {
        return true;
      }
    }
    return false;
  }

  public ArrayList<double[]> getEntityPoss() {
    return entity_poss;
  }

  public ArrayList<double[]> getAttackBeams(int pulse) {
    ArrayList<double[]> beams = new ArrayList<double[]>();

    for(int i = 0; i < entities.size(); i++) {
      MovingEntity alien = entities.get(i);
      Entity target = targets.get(i);

      if(alien.getHP() > 0 && target != null && !isTargetDead(target)
        && alien.getSLD(target.getX(), target.getY()) <= ATTACK_RADIUS) {
        double[] beam = beam_states.get(i);
        beam[0] = alien.getX();
        beam[1] = alien.getY();
        beam[2] = target.getX();
        beam[3] = target.getY();
        beam[4] = pulse;
        beams.add(beam);
      }
    }

    return beams;
  }

  private double getHealthPercentage(MovingEntity entity) {
    return entity.getMaxHP() > 0 ? (double)entity.getHP() / entity.getMaxHP() : 0;
  }
}

package viewmodels;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.sound.sampled.Clip;
import java.util.Random;
import models.*;
import utils.SoundManager;
import views.*;

// View Model yang mengatur pergerakan Game secara keseluruhan
public class Logic implements ActionListener, KeyListener, MouseListener {
  private JFrame f;
  private Achievements m_achieve;
  private View cur_view;
  private Character chars;
  private AlienSquad aliens;
  private Object objs;
  private String username;
  private Timer game_time, alien_start_timer, alien_wave_timer;
  private Clip menu_music, game_music;
  private int game_state = 0, f_w, f_h, b_pulse, b_icr, alien_extra;
  private int sc_fire, sc_destroy, sc_total;

  public Logic(JFrame frame, int width, int height) {
    f = frame;
    f_w = width;
    f_h = height;
    m_achieve = new Achievements();
    menu_music = SoundManager.getMusic("BackgroundMenu.wav");
    game_music = SoundManager.getMusic("BackgroundGame.wav");

    // Timer disini diatur lewat milisecond (1000 untuk 1 detik). Artinya, 1000 / 60 akan meng-set kecepatan
    // game pada 60 FPS
    game_time = new Timer(1000 / 60, this);
    alien_start_timer = new Timer(3000, new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        if(game_state == 1 && aliens != null) {
          aliens.spawnWave(75, 75, 4);
          SoundManager.playSound("Muehehehe.wav");
          
          f.repaint();
        }
        alien_wave_timer.start();
      }
    });
    alien_start_timer.setRepeats(false);
    alien_wave_timer = new Timer(10000, new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        if(game_state == 1 && aliens != null) {
          int i = 1, extra = alien_extra;

          while(i <= extra) {
            extra -= i;
            i++;
          }

          aliens.spawnWave(75, 75, 4 + (i - 1));
          SoundManager.playSound("Muehehehe.wav");
          
          f.repaint();
          alien_extra++;
        }
      }
    });

    setState(0);

    game_time.start();
  }

  public void gameStart() {
    objs = new Object();
    objs.add(925, 565, 150, 150, 1000, "ObjBaseGood.png");
    objs.add(75, 75, 150, 150, 1000, "ObjBaseBad.png");
    for(int row = 0; row < 4; row++) {
      for(int col = 0; col < 5; col++) {
        Random rand = new Random();
        int rand_x = rand.nextInt(-3, 3);
        int rand_y = rand.nextInt(-3, 3);

        objs.add((190 + col * 150) + (rand_x * 4), (100 + row * 130) + (rand_y * 4), 40, 80, 500, "ObjSolarPanel.png");
      }
    }

    chars = new Character();
    chars.add(820, 590, 50, 50, 100, 5, "CharAstronaut1.png");
    chars.add(840, 530, 50, 50, 100, 5, "CharAstronaut2.png");
    chars.add(890, 480, 50, 50, 100, 5, "CharAstronaut3.png");
    chars.add(950, 460, 50, 50, 100, 5, "CharAstronaut4.png");
    aliens = new AlienSquad();
    b_pulse = 0;
    b_icr = 2;
    alien_extra = 0;
    sc_fire = 0;
    sc_destroy = 0;
    sc_total = 0;
  }

  private void setState(int target) {
    if(target == 0) {
      if(game_state == 1) {
        saveGameResult();
      }
      game_state = 0;
      alien_start_timer.stop();
      alien_wave_timer.stop();
      
      if(cur_view != null) f.remove(cur_view);
      cur_view = new Menu(m_achieve.getAll(), f_w, f_h);
      f.add(cur_view);
      switchMusic(menu_music);
    } else if(target == 1) {
      username = ((Menu)cur_view).getUsername();
      this.gameStart();
      saveInitialAchievement();
      game_state = 1;

      if(cur_view != null) f.remove(cur_view);
      cur_view = new Game(f_w, f_h, objs.getSprts(), chars.getSprts());
      ((Game)cur_view).setObjPoss(objs.getEntityPoss());
      ((Game)cur_view).setSprtPoss(chars.getEntityPoss());
      ((Game)cur_view).setBeams(chars.getBeams(b_pulse));
      ((Game)cur_view).setAliens(aliens.getSprite(), aliens.getEntityPoss());
      ((Game)cur_view).setAlienBeams(aliens.getAttackBeams(b_pulse));
      ((Game)cur_view).setScore(sc_fire, sc_destroy, sc_total);
      f.add(cur_view);
      alien_start_timer.start();
      switchMusic(game_music);
    } else if(target == -1) {
      saveGameResult();
      game_state = -1;
      alien_start_timer.stop();
      alien_wave_timer.stop();
      if(cur_view instanceof Game) {
        ((Game)cur_view).setGameOver();
      }
      switchMusic(null);
      f.repaint();
      return;
    }

    cur_view.addKeyListener(this);
    cur_view.addMouseListener(this);
    cur_view.requestFocus();
    f.revalidate();
  }

  private void switchMusic(Clip active_music) {
    if(menu_music != null && menu_music != active_music) {
      menu_music.stop();
    }
    if(game_music != null && game_music != active_music) {
      game_music.stop();
    }
    if(active_music != null) {
      active_music.stop();
      active_music.setFramePosition(0);
      active_music.loop(Clip.LOOP_CONTINUOUSLY);
    }
  }

  private void saveInitialAchievement() {
    if(m_achieve.getAll(username) == null) {
      m_achieve.create(username, sc_destroy, sc_fire, sc_total);
    }
  }

  private void saveGameResult() {
    if(username == null || username.isEmpty()) {
      return;
    }

    Integer best_achievement = m_achieve.getAll(username);
    if(best_achievement == null) {
      if(m_achieve.create(username, sc_destroy, sc_fire, sc_total) > 0) {
        setNewBest();
      }
    } else if(sc_total > best_achievement
      && m_achieve.update(username, sc_fire, sc_destroy, sc_total) > 0) {
      setNewBest();
    }
  }

  private void setNewBest() {
    if(cur_view instanceof Game) {
      ((Game)cur_view).setNewBest();
    }
  }

  @Override 
  public void actionPerformed(ActionEvent e) {
    if(cur_view == null) {
      return;
    }

    if(game_state == 0) {
      if(cur_view.getStatus() == 1) {
        setState(1);
      } else if(cur_view.getStatus() == -1) {
        System.exit(0);
      }
    } else if(game_state == 1) {
      java.util.ArrayList<Entity> solar_panels = objs.getSolarPanels();
      int[] panel_health = new int[solar_panels.size()];
      for(int i = 0; i < solar_panels.size(); i++) {
        panel_health[i] = solar_panels.get(i).getHP();
      }

      chars.move();
      for(int i = 0; i < solar_panels.size(); i++) {
        Entity panel = solar_panels.get(i);
        if(panel_health[i] < panel.getMaxHP() && panel.getHP() == panel.getMaxHP()
          && !aliens.isAttacking(panel)) {
          sc_fire++;
        }
      }

      int living_astronauts = chars.getLivingCharacters().size();
      int aliens_killed = aliens.update(objs, chars);
      sc_destroy += aliens_killed;
      for(int i = 0; i < aliens_killed; i++) {
        SoundManager.playSound("AlienDead.wav");
      }

      int astronauts_killed = living_astronauts - chars.getLivingCharacters().size();
      for(int i = 0; i < astronauts_killed; i++) {
        SoundManager.playSound("AstronautDead.wav");
      }

      sc_total = (sc_fire * 100) + (sc_destroy * 10);
      ((Game)cur_view).setObjPoss(objs.getEntityPoss());
      ((Game)cur_view).setSprtPoss(chars.getEntityPoss());
      ((Game)cur_view).setBeams(chars.getBeams(b_pulse));
      ((Game)cur_view).setAliens(aliens.getSprite(), aliens.getEntityPoss());
      ((Game)cur_view).setAlienBeams(aliens.getAttackBeams(b_pulse));
      ((Game)cur_view).setScore(sc_fire, sc_destroy, sc_total);

      if(chars.getLivingCharacters().isEmpty()) {
        setState(-1);
      }

      if(b_pulse >= 32) b_icr = -2;
      if(b_pulse <= -32) b_icr = 2;
      b_pulse += b_icr;
    }

    f.repaint();
  }

  // Keyboard Input
  @Override public void keyTyped(KeyEvent e) {}
  @Override public void keyPressed(KeyEvent e) {
    if(game_state != 0) {
      if(e.getKeyCode() == KeyEvent.VK_SPACE) {
        setState(0);
      }
    }
    if(game_state == 1) {
      if(e.getKeyCode() == KeyEvent.VK_1) {
      }
      if(e.getKeyCode() == KeyEvent.VK_2) {
      }
      if(e.getKeyCode() == KeyEvent.VK_3) {
      }
      if(e.getKeyCode() == KeyEvent.VK_4) {
      }
    }
  }
  @Override public void keyReleased(KeyEvent e) {}

  // Mouse Input
  @Override public void mouseEntered(MouseEvent e) {}
  @Override public void mouseClicked(MouseEvent e) {}
  @Override public void mousePressed(MouseEvent e) {
    if(game_state == 1) {
      if(e.getButton() == MouseEvent.BUTTON1) {
        chars.targetAt(e.getX(), e.getY(), objs, aliens);
      }
      if(e.getButton() == MouseEvent.BUTTON3) {
        chars.cancelTargetAt(e.getX(), e.getY());
      }
    }
  }
  @Override public void mouseReleased(MouseEvent e) {}
  @Override public void mouseExited(MouseEvent e) {}
}

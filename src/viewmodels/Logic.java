package viewmodels;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.awt.event.MouseEvent;
import javax.swing.*;
import models.*;
import utils.*;
import views.*;

// View Model yang mengatur pergerakan Game secara keseluruhan
public class Logic implements ActionListener, KeyListener, MouseListener {
  private JFrame f;
  private Achievements m_achieve;
  private View cur_view;
  private Character chars;
  private Object objs;
  private Timer game_time;
  private int game_state = 0, f_w, f_h;

  public Logic(JFrame frame, int width, int height) {
    f = frame;
    f_w = width;
    f_h = height;
    m_achieve = new Achievements();

    chars = new Character();
    chars.add(500, 300, 50, 50, 100, 2, "CharGood.png");
    chars.add(20, 150, 50, 50, 100, 2, "CharGood.png");
    chars.add(20, 150, 50, 50, 100, 2, "CharGood.png");
    chars.add(20, 150, 50, 50, 100, 2, "CharGood.png");
    chars.add(20, 150, 50, 50, 100, 2, "CharGood.png");
    chars.add(20, 150, 50, 50, 100, 2, "CharGood.png");

    // Timer disini diatur lewat milisecond (1000 untuk 1 detik). Artinya, 1000 / 60 akan meng-set kecepatan
    // game pada 60 FPS
    game_time = new Timer(1000 / 60, this);

    setState(0);

    game_time.start();
  }

  private void setState(int target) {
    if(target == 0) {
      game_state = 0;
      
      if(cur_view != null) f.remove(cur_view);
      cur_view = new Menu(m_achieve.getAll(), f_w, f_h);
      f.add(cur_view);
    } else if(target == 1) {
      game_state = 1;

      if(cur_view != null) f.remove(cur_view);
      cur_view = new Game(f_w, f_h, chars.getSprts());
      ((Game)cur_view).setSprtPoss(chars.getEntityPoss());
      f.add(cur_view);
    }

    cur_view.addKeyListener(this);
    cur_view.addMouseListener(this);
    cur_view.requestFocus();
    f.revalidate();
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
      chars.move();
      ((Game)cur_view).setSprtPoss(chars.getEntityPoss());
    }

    f.repaint();
  }

  // Keyboard Input
  @Override public void keyTyped(KeyEvent e) {}
  @Override public void keyPressed(KeyEvent e) {
    if(game_state == 1) {
      if(e.getKeyCode() == KeyEvent.VK_SPACE) {
        setState(0);
      }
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
        chars.setTarget(0, e.getX(), e.getY());
        System.out.println("test1");
      }
      if(e.getButton() == MouseEvent.BUTTON3) {
        // chars.moveOne(0, e.getX(), e.getY());
        // ((Game)cur_view).setSprtPoss(chars.getEntityPoss());
        // System.out.println("test2");
      }
    }
  }
  @Override public void mouseReleased(MouseEvent e) {}
  @Override public void mouseExited(MouseEvent e) {}
}

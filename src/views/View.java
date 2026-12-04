package views;

import javax.swing.*;

public class View extends JPanel {
  protected int status;

  public View() {
    setFocusable(true);
  }

  public int getStatus() {
    return status;
  }
}
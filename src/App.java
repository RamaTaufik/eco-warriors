import javax.swing.*;
import viewmodels.*;

public class App {
  public static void main(String[] args) {
    int width = 1000, height = 640;
    JFrame frame = new JFrame("Eco Survivor");

    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(width, height);
    frame.setLocationRelativeTo(null);
    frame.setResizable(false);

    Logic logic = new Logic(frame, width, height);

    frame.pack();
    frame.setVisible(true);
  }
}
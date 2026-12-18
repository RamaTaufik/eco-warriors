import javax.swing.*;
import viewmodels.*;

// Saya Rama Taufik Azkia sebagai manusia yang berTuhan, saya mengerjakan evaluasi 
// Tugas Masa Depan dalam mata kuliah Desain dan Pemrograman Berorientasi 
// Objek untuk keberkahanNya maka saya tidak melakukan kecurangan seperti 
// yang telah dispesifikasikan. Aamiin. 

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
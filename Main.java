import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        JFrame f = new JFrame("My First Swing App");
        
        JLabel l = new JLabel("Hello, Friend!", SwingConstants.CENTER);
        f.add(l);

        f.setSize(300, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}

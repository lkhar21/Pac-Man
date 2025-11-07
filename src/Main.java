import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        int rowCount = 21;
        int colCount = 19;
        int tileSize = 32;
        int width = colCount * tileSize;
        int height = rowCount * tileSize;

        JFrame frame = new JFrame("PacMan");
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(width, height);
        PacMan pacManGame = new PacMan();
        frame.add(pacManGame);
        frame.pack();
        pacManGame.requestFocus();


        System.out.println("Hello, World!");
    }
}
import javax.swing.*;
import java.awt.*;

public class Game {
    public static void main(String[] args) {
        // Tạo cửa sổ
        JFrame mainWindow = new JFrame("Flappy Bird");
        mainWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainWindow.setResizable(false);

        Background background = new Background();
        mainWindow.add(background);

        mainWindow.pack();            
        mainWindow.setLocationRelativeTo(null);
        mainWindow.setVisible(true);
        
        background.requestFocusInWindow();
    }
}
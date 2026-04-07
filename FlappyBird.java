import javax.swing.*;
import java.awt.*;

public class FlappyBird {
    public Image image;
    public int x = 20;
    public int y = 340;
    public int height = 24;
    public int width = 34;

    public FlappyBird() {
        this.image = new ImageIcon("./images/flappybird.png").getImage();
    }
}

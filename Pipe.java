import javax.swing.*;
import java.awt.*;

public class Pipe {
    public Image image;
    public int x = 0;
    public int y = 0;
    public int height = 900;
    public int width = 55;
    public boolean isTopPipe;
    public boolean passed = false;

    public Pipe(boolean isTopPipe) {
        this.isTopPipe = isTopPipe;
        this.image = new ImageIcon(isTopPipe ? "./images/toppipe.png" : "./images/bottompipe.png").getImage();
    }
}

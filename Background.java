import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Background extends JPanel implements ActionListener, KeyListener{

    int point = 0;
    boolean gameOver = false;
    boolean gameWin = false;
    int bgX = 0, bgY = 0;
    int bgHeight = 640, bgWidth = 360;
    int velocityForBird = 0, velocityForPipe = 8, velocityForBg = 1; 
    int gravity = 1;
    int pipeGap = 150;
    int pipeSpace = 220;

    Image backgroundImage;
    FlappyBird flappyBird = new FlappyBird();
    ArrayList<Pipe> pipesTop = new ArrayList<>();
    ArrayList<Pipe> pipesBottom = new ArrayList<>();
    Timer timer;

    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}

    public void addPipe() {
        int previousX = bgWidth - 55 - pipeSpace; 
        for (int i = 0; i < 10; i++) {
            Pipe topPipe = new Pipe(true);
            topPipe.height = 300 + (int)(Math.random() * 200 - 100);

            Pipe bottomPipe = new Pipe(false);
            bottomPipe.y = topPipe.height + pipeGap;
            bottomPipe.height = bgHeight - bottomPipe.y;

            topPipe.x = bottomPipe.x = previousX + pipeSpace;
            previousX = topPipe.x;
            pipesTop.add(topPipe);
            pipesBottom.add(bottomPipe);
        }
    }

    Background() {
        timer = new Timer (1000/60, this);
        
        this.backgroundImage = new ImageIcon("./images/flappybirdbg.png").getImage();
        addPipe();
        setPreferredSize(new Dimension(360, 640));
        setFocusable(true);
        addKeyListener(this);
        timer.start();
    }

    public boolean checkCollistion(FlappyBird flappyBird, ArrayList<Pipe> pipesTop, ArrayList<Pipe> pipesBottom) {
        for (int i = 0; i < pipesTop.size(); i++) {
            Pipe topPipe = pipesTop.get(i);
            Pipe bottomPipe = pipesBottom.get(i);
            if (flappyBird.x <= topPipe.x + topPipe.width && flappyBird.x + flappyBird.width >= topPipe.x) {
                if (flappyBird.y <= topPipe.height || flappyBird.y + flappyBird.height >= bottomPipe.y) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        int pipeWidth = pipesTop.get(0).width;
        int longestX = pipesTop.get(0).x;
        for (int i = 1; i < pipesTop.size(); i++) {
            if (pipesTop.get(i).x > longestX) {
                longestX = pipesTop.get(i).x;
            }
        }
        
        for (int i = 0; i < pipesTop.size(); i++) {
            pipesTop.get(i).x -= velocityForPipe;
            pipesBottom.get(i).x -= velocityForPipe;
            
            if (pipesTop.get(i).x + pipeWidth < flappyBird.x && !pipesTop.get(i).passed) {
                point += 1;
                pipesTop.get(i).passed = true;
                if (point >= 999) {
                    gameWin = true;
                    timer.stop();
                    repaint();
                    return;
                }
            }
            
            if (pipesTop.get(i).x + pipeWidth < 0) {
                int newHeight = 300 + (int)(Math.random() * 200 - 100);
                
                pipesTop.get(i).height = newHeight;
                pipesBottom.get(i).y = newHeight + pipeGap;
                pipesBottom.get(i).height = bgHeight - pipesBottom.get(i).y;

                pipesTop.get(i).x = longestX + pipeSpace;
                pipesBottom.get(i).x = longestX + pipeSpace;
                pipesTop.get(i).passed = false;

                longestX = pipesTop.get(i).x;
            }
        }

        bgX -= velocityForBg;
        if (bgX + bgWidth <= 0) {
            bgX = 0;
        }

        velocityForBird += gravity;
        flappyBird.y += velocityForBird;

        if (checkCollistion(flappyBird, pipesTop, pipesBottom)) {
            gameOver = true;
            timer.stop();
            repaint();
            return;
        }

        if (flappyBird.y >= getHeight() - flappyBird.height) {
            flappyBird.y = getHeight()- flappyBird.height;
            gameOver = true;
            timer.stop();
            repaint();
            return;
        }

        if (flappyBird.y <= 0) {
            flappyBird.y = 0;
            gameOver = true;
            timer.stop();
            repaint();
            return;
        }

        repaint();
    }

    public void resetGame() {
        point = 0;
        gameOver = false;
        gameWin = false;
        velocityForBird = 0;
        flappyBird.y = 340;
        bgX = 0;
        pipesTop.clear();
        pipesBottom.clear();
        addPipe();
        timer.start();
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE || e.getKeyCode() == KeyEvent.VK_ENTER) {
            if (gameOver) {

            } else {
                velocityForBird = -10;
            }
        } else if (e.getKeyCode() == KeyEvent.VK_R && (gameOver || gameWin)) {
            resetGame();
        }
    }

    public void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);

        graphics.drawImage(backgroundImage, bgX, bgY, bgWidth, bgHeight, null);
        graphics.drawImage(backgroundImage, bgX + bgWidth, bgY, bgWidth, bgHeight, null);
        graphics.drawImage(flappyBird.image, flappyBird.x, flappyBird.y, flappyBird.width, flappyBird.height, null);
        for (int i = 0; i<pipesTop.size(); i++) {
            graphics.drawImage(pipesTop.get(i).image,  pipesTop.get(i).x, pipesTop.get(i).y, pipesTop.get(i).width, pipesTop.get(i).height, null);
            graphics.drawImage(pipesBottom.get(i).image, pipesBottom.get(i).x, pipesBottom.get(i).y, pipesBottom.get(i).width, pipesBottom.get(i).height, null);
        }

        graphics.setColor(Color.WHITE);
        graphics.setFont(new Font("Arial", Font.BOLD, 20));
        graphics.drawString("Score: " + point, 10, 30);

        if (gameOver) {
            graphics.setColor(Color.RED);
            graphics.setFont(new Font("Arial", Font.BOLD, 40));
            graphics.drawString("Game Over!", bgWidth / 2 - 100, bgHeight / 2 - 20);
            graphics.setFont(new Font("Arial", Font.BOLD, 20));
            graphics.drawString("Press R to Restart!", bgWidth / 2 - 80, bgHeight / 2 + 20);
        } else if (gameWin) {
            graphics.setColor(Color.GREEN);
            graphics.setFont(new Font("Arial", Font.BOLD, 40));
            graphics.drawString("You Win!", bgWidth / 2 - 80, bgHeight / 2 - 20);
            graphics.setFont(new Font("Arial", Font.BOLD, 20));
            graphics.drawString("Press R to Restart!", bgWidth / 2 - 80, bgHeight / 2 + 20);
        }
    }
}

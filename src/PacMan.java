import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.HashSet;
import java.util.Random;

public class PacMan extends JPanel implements ActionListener , KeyListener {


     class Block {
        int x;
        int y;
        int width;
        int height;
        Image image;
        int startX;
        int startY;

        char direction = 'U';
        int velocityX = 0;
        int velocityY = 0;

        Block(int x, int y, int width, int height, Image image) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.image = image;
            this.startX = x;
            this.startY = y;
        }

        void updateDirection(char ch) {
            char prev = this.direction;
            direction = ch;
            updateVelocity();
            this.x += velocityX;
            this.y += velocityY;

            for(Block wall: walls){
                if(collision(pacman,wall)){
                    pacman.x -= pacman.velocityX;
                    pacman.y -= pacman.velocityY;
                    this.direction = prev;
                    updateVelocity();
                }
            }

        }
        void updateVelocity() {
            if(direction == 'U') {
                this.velocityX=0;
                this.velocityY= -tileSize/4;
            }else if(direction == 'D') {
                this.velocityX=0;
                this.velocityY=tileSize/4;
            }else if(direction == 'L') {
                this.velocityX=-tileSize/4;
                this.velocityY=0;
            }else if(direction == 'R') {
                this.velocityX=tileSize/4;
                this.velocityY=0;
            }
        }

        void reset() {
            this.x = startX;
            this.y = startY;
         }


    }





    private int rowCount = 21;
    private int colCount = 19;
    private int tileSize = 32;
    private int width = colCount * tileSize;
    private int height = rowCount * tileSize;

    private Image wallImage;
    private Image blueGhostImage;
    private Image orangeGhostImage;
    private Image pinkGhostImage;
    private Image redGhostImage;

    private Image pacmanUpImage;
    private Image pacmanDownImage;
    private Image pacmanLeftImage;
    private Image pacmanRightImage;


    Timer gameLoop;

    char[] directions = {'U','D','L','R'};
    Random rand = new Random();

    int score =0;
    int lives =3;
    boolean gameOver = false;

    private String[] tileMap = {
            "XXXXXXXXXXXXXXXXXXX",
            "X        X        X",
            "X XX XXX X XXX XX X",
            "X                 X",
            "X XX X XXXXX X XX X",
            "X    X       X    X",
            "XXXX XXXX XXXX XXXX",
            "OOOX X       X XOOO",
            "XXXX X XXrXX X XXXX",
            "O       bpo       O",
            "XXXX X XXXXX X XXXX",
            "OOOX X       X XOOO",
            "XXXX X XXXXX X XXXX",
            "X        X        X",
            "X XX XXX X XXX XX X",
            "X  X     P     X  X",
            "XX X X XXXXX X X XX",
            "X    X   X   X    X",
            "X XXXXXX X XXXXXX X",
            "X                 X",
            "XXXXXXXXXXXXXXXXXXX"
    };
    HashSet<Block> walls;
    HashSet<Block> ghosts;
    HashSet<Block> foods;
    Block pacman;




    public PacMan() {

        setPreferredSize(new Dimension(width, height));
        setBackground(Color.BLACK);
        addKeyListener(this);
        setFocusable(true);

        wallImage = new ImageIcon(getClass().getResource("./images/wall.png")).getImage();
        blueGhostImage = new ImageIcon(getClass().getResource("./images/blueGhost.png")).getImage();
        orangeGhostImage = new ImageIcon(getClass().getResource("./images/orangeGhost.png")).getImage();
        pinkGhostImage = new ImageIcon(getClass().getResource("./images/pinkGhost.png")).getImage();
        redGhostImage = new ImageIcon(getClass().getResource("./images/redGhost.png")).getImage();

        pacmanUpImage = new ImageIcon(getClass().getResource("./images/pacmanUp.png")).getImage();
        pacmanDownImage = new ImageIcon(getClass().getResource("./images/pacmanDown.png")).getImage();
        pacmanLeftImage = new ImageIcon(getClass().getResource("./images/pacmanLeft.png")).getImage();
        pacmanRightImage = new ImageIcon(getClass().getResource("./images/pacmanRight.png")).getImage();
        loadMap();

        for(Block ghost: ghosts){
            char newdirection = directions[rand.nextInt(4)];
            ghost.updateDirection(newdirection);
        }


        gameLoop = new Timer(50,this);
        gameLoop.start();
    }

    public void loadMap(){
        walls = new HashSet<>();
        ghosts = new HashSet<>();
        foods = new HashSet<>();
        for(int r = 0 ; r < rowCount ; r++){
            for(int c = 0 ; c < colCount ; c++){
             char ch = tileMap[r].charAt(c);
             int x = c*tileSize;
             int y = r*tileSize;


             switch(ch){
                 case 'X':
                     Block wall = new Block(x,y,tileSize,tileSize,wallImage);
                     walls.add(wall);
                     break;
//                 case 'O':
//                     Block block = new Block(x,y,tileSize,tileSize,wallImage);
//                     System.out.println("O");
//                     break;
                 case 'r':
                     Block redGhost = new Block(x,y,tileSize,tileSize,redGhostImage);
                     ghosts.add(redGhost);
                     break;
                 case 'p':
                     Block pinkGhost = new Block(x,y,tileSize,tileSize,pinkGhostImage);
                     ghosts.add(pinkGhost);
                     break;
                 case 'b':
                     Block blueGhost = new Block(x,y,tileSize,tileSize,blueGhostImage);
                     ghosts.add(blueGhost);
                     break;
                 case 'o':
                     Block orangeGhost = new Block(x,y,tileSize,tileSize,orangeGhostImage);
                     ghosts.add(orangeGhost);
                     break;
                 case 'P':
                     pacman = new Block(x,y,tileSize,tileSize,pacmanUpImage);
                     System.out.println(x + " " + y);
                     break;
                 case ' ':
                     Block food = new Block(x+14,y+14,4,4,null);
                     foods.add(food);
                     break;

             }

            }
        }
    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);
        draw(g);
    }
    public void draw(Graphics g){
        g.drawImage (pacman.image,pacman.x,pacman.y, pacman.width ,pacman.height,null);
        for(Block block : walls){
            g.drawImage(block.image,block.x,block.y,block.width,block.height,null);
        }
        for(Block block : ghosts){
            g.drawImage(block.image,block.x,block.y,block.width,block.height,null);
        }
        g.setColor(Color.white);
        for(Block block : foods){
            g.fillRect(block.x,block.y,block.width,block.height);
        }

        g.setFont(new Font("Arial",Font.PLAIN,18));
        if(gameOver){
            g.drawString("GAME OVER "+String.valueOf(score),tileSize/2,tileSize/2);
        }else{
            g.drawString("X: "+String.valueOf(lives) + "SCORE "+String.valueOf(score),tileSize/2,tileSize/2);
        }

    }



    public void move(){
        pacman.x += pacman.velocityX;
        pacman.y += pacman.velocityY;
        for(Block wall: walls){
            if(collision(pacman,wall) || pacman.x <= 0 || pacman.x + pacman.width >= width) {
                pacman.x -= pacman.velocityX;
                pacman.y -= pacman.velocityY;
                break;
            }
        }
        for(Block ghost: ghosts){

            if(collision(ghost,pacman)){
                lives -=1;
                if(lives == 0){
                    gameOver = true;
                    return;
                }
                resetPosition();

            }


            if(ghost.y == 9*tileSize && ghost.direction != 'D' && ghost.direction != 'U'){
                ghost.updateDirection('U');
            }
            ghost.x += ghost.velocityX;
            ghost.y += ghost.velocityY;
            for(Block wall: walls){
                if(collision(ghost,wall) || ghost.x <= 0 || ghost.x + ghost.width >= width){
                    ghost.x -= ghost.velocityX;
                    ghost.y -= ghost.velocityY;
                    char newdirection = directions[rand.nextInt(4)];
                    ghost.updateDirection(newdirection);
                }
            }

        }


        Block food = null;
        for(Block Food: foods){
            if(collision(pacman,Food)){
                   food = Food;
                   score +=10;
            }

        }
        foods.remove(food);

        if(foods.isEmpty()){
            loadMap();
            resetPosition();

        }

    }

    public static boolean collision(Block a, Block b){

      return  a.x < b.x + b.width &&
              b.x < a.x + a.width &&
              a.y < b.y + b.height &&
              b.y < a.y + a.height;
    }

    public void resetPosition(){
        pacman.reset();
        pacman.velocityX = 0;
        pacman.velocityY = 0;
        for(Block ghost: ghosts){
            ghost.reset();
            char newdirection = directions[rand.nextInt(4)];
           ghost.updateDirection(newdirection);

        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        repaint();
        move();
        if(gameOver){
            gameLoop.stop();
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {

        if(gameOver){
            loadMap();
            resetPosition();
            lives= 3;
            score = 0;
            gameOver = false;
            gameLoop.start();

        }


        System.out.println("hey event: "+e.getKeyCode());

        if(e.getKeyCode() == KeyEvent.VK_UP){
            pacman.updateDirection('U');
            pacman.image = pacmanUpImage;
        }else if(e.getKeyCode() == KeyEvent.VK_DOWN){
            pacman.updateDirection('D');
            pacman.image = pacmanDownImage;
        }else if(e.getKeyCode() == KeyEvent.VK_LEFT){
            pacman.updateDirection('L');
            pacman.image = pacmanLeftImage;
        }else if(e.getKeyCode() == KeyEvent.VK_RIGHT){
            pacman.updateDirection('R');
            pacman.image = pacmanRightImage;
        }

    }
}

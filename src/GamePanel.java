import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.imageio.ImageIO;
import java.io.File;

public class GamePanel extends JPanel implements ActionListener {

    Timer timer;

    Player player;
    ArrayList<Enemy> enemies = new ArrayList<>();
    ArrayList<Coin> coins = new ArrayList<>();
    ArrayList<QuestionCoin> questionCoins = new ArrayList<>();

    int score = 0;
    int health = 100;

    boolean gamePaused = false;

    Random rand = new Random();

    Image grass;
    Image path;

    int scrollY = 0;

    public GamePanel(){

        setFocusable(true);
        requestFocusInWindow();
        setLayout(null);

        try{
            grass = ImageIO.read(new File("assets/grass.png"));
            path = ImageIO.read(new File("assets/path.png"));
        }catch(Exception e){
            e.printStackTrace();
        }

        player = new Player(375,500,50,50);

        spawnObjects();

        addKeyListener(new KeyAdapter(){

            public void keyPressed(KeyEvent e){
                player.keyPressed(e);
            }

            public void keyReleased(KeyEvent e){
                player.keyReleased(e);
            }
        });

        timer = new Timer(20,this);
    }

    public void startGame(){
        timer.start();
    }

    public void spawnObjects(){

        enemies.add(new Enemy(375, rand.nextInt(300),50,50));
        coins.add(new Coin(375, rand.nextInt(300),30,30));
        questionCoins.add(new QuestionCoin(375, rand.nextInt(300),40,40));
    }

    public void actionPerformed(ActionEvent e){

        if(!gamePaused){

            player.move();

            moveWorld();

            checkCollisions();

            if(rand.nextInt(100) < 2){
                spawnObjects();
            }
        }

        repaint();
    }

    public void moveWorld(){

        for(Enemy enemy : enemies){
            enemy.y += 3;
        }

        for(Coin coin : coins){
            coin.y += 3;
        }

        for(QuestionCoin qc : questionCoins){
            qc.y += 3;
        }

        enemies.removeIf(e -> e.y > 600);
        coins.removeIf(c -> c.y > 600);
        questionCoins.removeIf(q -> q.y > 600);
    }

    public void checkCollisions(){

        Rectangle playerRect = player.getBounds();

        coins.removeIf(c -> {

            if(playerRect.intersects(c.getBounds())){
                score += 10;
                return true;
            }

            return false;
        });

        questionCoins.removeIf(q -> {

            if(playerRect.intersects(q.getBounds())){

                gamePaused = true;
                askQuestion();
                return true;
            }

            return false;
        });

        for(Enemy enemy : enemies){

            if(playerRect.intersects(enemy.getBounds())){

                health -= 10;

                if(health <= 0){

                    JOptionPane.showMessageDialog(this,"Game Over!\nScore: "+score);

                    System.exit(0);
                }

                player.resetPosition();
            }
        }
    }

    public void askQuestion(){

        String[] options = {"15","510","105","Error"};

        int ans = JOptionPane.showOptionDialog(
                this,
                "What is output of: int x=5; int y=10; System.out.println(x+y);",
                "Java Question",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]);

        if(ans == 0){

            score += 20;

            JOptionPane.showMessageDialog(this,"Correct!");
        }
        else{

            health -= 10;

            JOptionPane.showMessageDialog(this,"Wrong! Correct answer is 15");
        }

        gamePaused = false;
    }

    public void paintComponent(Graphics g){

        super.paintComponent(g);

        g.drawImage(grass,0,0,800,600,null);
        g.drawImage(path,350,0,100,600,null);

        player.draw(g);

        for(Enemy e : enemies)
            e.draw(g);

        for(Coin c : coins)
            c.draw(g);

        for(QuestionCoin q : questionCoins)
            q.draw(g);

        g.setColor(Color.YELLOW);
        g.setFont(new Font("Arial",Font.BOLD,20));

        g.drawString("Score: "+score,10,30);
        g.drawString("Health: "+health,10,60);
    }
}
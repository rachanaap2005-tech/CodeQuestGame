import java.awt.*;
import java.awt.event.KeyEvent;
import javax.imageio.ImageIO;
import java.io.File;

public class Player {

    int x,y,width,height;
    int dx=0,dy=0;
    Image img;

    public Player(int x,int y,int w,int h){

        this.x=x;
        this.y=y;
        this.width=w;
        this.height=h;

        try{
            img = ImageIO.read(new File("assets/player.png"));
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void move(){

        x += dx;
        y += dy;

        if(x < 350) x = 350;
        if(x + width > 450) x = 450-width;

        if(y < 0) y = 0;
        if(y + height > 600) y = 600-height;
    }

    public void keyPressed(KeyEvent e){

        int key = e.getKeyCode();

        if(key == KeyEvent.VK_LEFT) dx = -5;
        if(key == KeyEvent.VK_RIGHT) dx = 5;
        if(key == KeyEvent.VK_UP) dy = -5;
        if(key == KeyEvent.VK_DOWN) dy = 5;
    }

    public void keyReleased(KeyEvent e){

        int key = e.getKeyCode();

        if(key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT) dx = 0;
        if(key == KeyEvent.VK_UP || key == KeyEvent.VK_DOWN) dy = 0;
    }

    public void draw(Graphics g){
        g.drawImage(img,x,y,width,height,null);
    }

    public Rectangle getBounds(){
        return new Rectangle(x,y,width,height);
    }

    public void resetPosition(){
        x=375;
        y=500;
    }
}
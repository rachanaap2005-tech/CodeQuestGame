import java.awt.*;
import javax.imageio.ImageIO;
import java.io.File;

public class QuestionCoin {

    int x,y,width,height;
    Image img;

    public QuestionCoin(int x,int y,int w,int h){

        this.x=x;
        this.y=y;
        this.width=w;
        this.height=h;

        try{
            img = ImageIO.read(new File("assets/question.png"));
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void draw(Graphics g){
        g.drawImage(img,x,y,width,height,null);
    }

    public Rectangle getBounds(){
        return new Rectangle(x,y,width,height);
    }
}
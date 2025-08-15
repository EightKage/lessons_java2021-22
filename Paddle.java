import java.awt.*;

public class Paddle {
   int xPos;
   int yPos;
   int height;
   int width;
   Color color;
 
 public void draw(Graphics page){
     page.setColor(color);
     page.fillRect(xPos, yPos, width, height);
 }
}

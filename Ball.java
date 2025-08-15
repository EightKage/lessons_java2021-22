import java.awt.*;
import javax.swing.*;
public class Ball {
   int radius;         //size of the ball
   int x;              //position of the ball horiz.
   int dx;             //horizontal position change every clock tick
   int y;              //position of the ball vert.
   int dy;             //vertical position change every clock tick
   Color color;
 
 public Ball(){
    radius = 30;      //set size of the ball
    color = new Color(255, 255 ,255);   //set color of the Ball
    x = 340;          
    y = 220;
    dx = 2;           
    dy = 1;
 }//Ball
 
 public void draw(Graphics page){
     page.setColor(color);
     page.fillOval(x, y, radius, radius);
 }//draw
 
 public void move(){
    x = x + dx;
    y = y + dy;
 }//move
}//Ball

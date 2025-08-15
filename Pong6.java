
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


public class Pong6{
  
  
   //-----------------------------------------------------
   //the main method
   //-----------------------------------------------------
   public static void main(String[] args) throws Exception{

      //create a frame and a panel
      JFrame frame = new JFrame("Simple Pong");
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      MyPanel mp = new MyPanel();

      //add the panel to the frame
      frame.getContentPane().add(mp);
      frame.pack();
      frame.setVisible(true);

   }//main
}//Pong

//xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx


//xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
//inheritance is used here: MyPanel is a subclass of JPanel
//xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx

class MyPanel extends JPanel{
   private Ball ball = new Ball();
   
   //specify the initial positions of the paddles
   private HPaddle tPaddle = new HPaddle(0,0);   
   private HPaddle bPaddle = new HPaddle(0,440);
   private VPaddle rPaddle = new VPaddle(690,0);
   private VPaddle lPaddle = new VPaddle(0,0);
   
   private Color colorBackground;
   private int time;
   private int score;
   private int delay = 30;   //increase to slow the game down, increase to speed it up

   private JLabel timeLabel = new JLabel();
   private JLabel scoreLabel = new JLabel();
   private JLabel speedLabel = new JLabel();

   private Timer timer = new Timer(delay, new TimerListener( ));


   //--------------------------------------
   //A constructor
   //--------------------------------------
   public MyPanel(){

      //create an object so that mouse movements are processed (it listens for mouse events)
      PaddleMotion movePaddle = new PaddleMotion();
      
      //MouseRelatedStuff miceActivities = new MouseRelatedStuff();
      addMouseListener(new MouseRelatedStuff());
      addMouseMotionListener(movePaddle); 

      //add a labels to the panel
      timeLabel.setForeground(Color.WHITE);
      scoreLabel.setForeground(Color.WHITE);
      speedLabel.setForeground(Color.WHITE);
      add(timeLabel);
      add(scoreLabel);
      add(speedLabel);

      //set the size of the panel
      setPreferredSize(new Dimension(700, 450)); //700 450
      time = 0;
      score = 0;

      //cccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccc
      //Specify the color of the paddles and the background color
      //RGB: amount of red, amount of green, amount of blue
      //     values are integers in the range 0..255
      //     (int)(256 * Math.random()) will generate a random int
      //cccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccc
      //bPaddle.color = new Color(255, 255, 255);
      bPaddle.color = new Color( 255, 255, 255);
      tPaddle.color = new Color(255, 255, 255);
      lPaddle.color = new Color(255, 255, 255);
      rPaddle.color = new Color(255, 255, 255);
      colorBackground = new Color(0, 0, 0);

      //xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
      //the next two lines set the color of the background and start the timer
      //don't modify these two lines
      //xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
      setBackground(colorBackground);  
      timer.start( ); 

   }//MyPanel constructor

   //xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
   //just a simple routine that shrinks the paddles and the ball
   //xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
   public void rescale(Ball ball, HPaddle top, HPaddle bottom, VPaddle left, VPaddle right, double scale){
      System.out.println("Just called with scale = " + scale);
      ball.radius = (int) (ball.radius * scale);
      bottom.width = (int)(bottom.width * scale);
      top.width = (int)(top.width * scale);
      left.height = (int)(left.height * scale);
      right.height = (int)(right.height * scale);
   }//rescale


   //xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
   //paintComponent is called every time MyPanel object needs to be drawn
   //essentially, this will occur every time the clock ticks
   //xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
   public void paintComponent(Graphics page){
      super.paintComponent(page);
      ball.draw(page);

      //draw the 4 paddles (X, Y) are the locations of the upper left corner of the paddle
      lPaddle.draw(page);
      rPaddle.draw(page);
      tPaddle.draw(page);
      bPaddle.draw(page);
   }//paintComponent


   //xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
   //This specifies what happens every time the clock clicks
   //xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
   private class TimerListener implements ActionListener{

      public void actionPerformed(ActionEvent event){
        //every 10000 clock ticksseconds set the background color to black
        //You can do something more interesting than this
        if (time % 10000 == 0){
            ball.radius = ball.radius;
            colorBackground = new Color(0, 0, 0);
            setBackground(colorBackground);  

        }//
         
         //increment time and display change your JLabel to reflect it
         time++;
         timeLabel.setText("Elapsed Time = " + ((time * delay) / 1000) + "s");
         

         //change the position of the ball 
         ball.move();
         
         //redraw the scene
         repaint();
         
         //cccccccccccccccccccccccccccccccccccc
         //process the left paddle and wall
         //cccccccccccccccccccccccccccccccccccc

         //change ball direction if hits the left paddle
         if (ball.x <= lPaddle.xPos + lPaddle.width) //ball has reached left paddle
            if (ball.y + ball.radius >= lPaddle.yPos)  //ball is below top of paddle  
            if (ball.y <= lPaddle.yPos + lPaddle.height) //ball is above bottom of paddle
            if (ball.x - ball.dx >= lPaddle.xPos + lPaddle.width) //ball has just reached paddle
            if (ball.dx < 0)   //ball is moving left
               {
               ball.dx *= -1;                             //ball starts moving to the right
               ball.x = lPaddle.xPos + lPaddle.width + 1; //put it to the right of the paddle
               score = score + 1;                         //increment the score
               scoreLabel.setText(" Current Score = " + score); //print the score
            }//if

         //game over if ball hits the left wall of the window
         if (ball.x <= 0){
            timer.stop();
            scoreLabel.setText(" Game Over . . . Total Score = " + score);
         }//if


         //ccccccccccccccccccccccccccccccccccc
         //process the bottom paddle and wall
         //ccccccccccccccccccccccccccccccccccc

         //change the ball direction if it hits the bottom paddle
         //bottom paddle bottom is at y = bPaddle.yPos (top of the screen is y = 0)
         //ball just moved vertically by changeY
         if (ball.y + ball.radius >= bPaddle.yPos) //ball has reached the bottom paddle
            if (ball.x + ball.radius >= bPaddle.xPos) //ball is right of the left boundary of the paddle 
               if (ball.x <= bPaddle.xPos + bPaddle.width) //ball is left of the right boundary
                  if (ball.y + ball.radius - ball.dy <= bPaddle.yPos) //ball has just reached the paddle
                     if (ball.dy > 0) //ball is moving down
                        {
                        ball.dy *= -1;            //ball should start moving up
                        ball.y = bPaddle.yPos - ball.radius; //put it above the paddle
                        score = score + 1;             //increment the score
                        scoreLabel.setText(" Current Score = " + score); //print the score
                      }//if

         //the game is over if the ball hits the bottom of the window
         if (ball.y + ball.radius >= 450){
            timer.stop();
            scoreLabel.setText("     Game Over . . . Total Score = " + score); 
         }//if ball hit the bottom of window


        //cccccccccccccccccccccccccccccccc
        //process the top paddle and wall
        //cccccccccccccccccccccccccccccccc
        //change the ball direction if it hits the top paddle
        if (ball.y <= 10 + tPaddle.yPos) //ball has reached the lower part of the top paddle
           if (ball.x + ball.radius >= tPaddle.xPos) //ball is right of the left boundary of the paddle 
              if (ball.x <= tPaddle.xPos + tPaddle.width) //ball is left of the right boundary
                 if (ball.y - ball.dy > 10 + tPaddle.yPos) //ball has just reached the paddle
                    if (ball.dy < 0) //ball is moving up
                    {
                       ball.dy *= -1;              //ball should start moving down
                       ball.y = 11 + tPaddle.yPos; //put it below the paddle
                       score = score + 1;          //increment the score
                       scoreLabel.setText(" Current Score = " + score); //print the score
                    }//if
   
        //see if ball hit the top wall --- if so then end the game
        if (ball.y <= 0){
           timer.stop();
           scoreLabel.setText(" Game Over . . . Total Score = " + score);
        }//if


       //ccccccccccccccccccccccccccccccccc
       //process the right paddle and wall
       //ccccccccccccccccccccccccccccccccc

       //see if the ball hits the right paddle --- bounce if it did
       if ( (ball.x + ball.radius) >= rPaddle.xPos)  //ball just reached the right paddle
          if (ball.y + ball.radius >= rPaddle.yPos) //ball is below upper part of paddle
             if (ball.y <= rPaddle.yPos + rPaddle.height) //ball is above lower part of paddle
                if (ball.x + ball.radius - ball.dx <= rPaddle.xPos) //ball just reached the paddle
                   if (ball.dx > 0){ //ball is moving right
                      ball.x = rPaddle.xPos - ball.radius - 1;  //move ball to the left of the paddle
                      ball.dx = -ball.dx;                //ball starts moving left
                      score = score + 1;                //increment score
                      scoreLabel.setText(" Current Score = " + score);
                   }//if
                   
       //end game if ball hits right wall
       if (ball.x + ball.radius >= 700){
           timer.stop();
           scoreLabel.setText("     Game Over . . . Total Score = " + score);
       }//if ball hit the right wall
      
       //xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
  

      }//actionPerformed
   }//TimerListener


   //xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
   //This specifies that the paddle follows the mouse
   //xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
   private class PaddleMotion implements MouseMotionListener{
      public void mouseMoved(MouseEvent e){
         lPaddle.yPos = e.getY();
         rPaddle.yPos = e.getY();

         tPaddle.xPos = e.getX();
         bPaddle.xPos = e.getX();
         repaint();
      }//mouseMoved

      //nothing done if the mouse is dragged
      public void mouseDragged(MouseEvent e){} 
      
   }//end class PaddleMotion

   private class MouseRelatedStuff implements MouseListener{
     
      //what happens when the mouse clicked?
      public void mouseClicked(MouseEvent e) {
       time = 0;  
       score = 0;
       timer.start(); 
       scoreLabel.setText("Current Score = " + score);
       if (rPaddle.xPos - lPaddle.xPos > 100){
          lPaddle.xPos += 25;
          rPaddle.xPos -= 25;
       }
       if (bPaddle.yPos - tPaddle.yPos > 100){
          tPaddle.yPos += 25;
          bPaddle.yPos -= 25;
       }
       
       
       
       }//mouseClicked
      
      //what happens when the mouse exits the panel? When it reappears?
      public void mouseExited(MouseEvent e){System.out.println("Get back here");}
      public void mouseEntered(MouseEvent e){System.out.println("Please leave");}
      public void mouseReleased(MouseEvent e){}
      public void mousePressed(MouseEvent e){}
   }//MouseRelatedStuff
   
   
}//MyPanel


package lesson;

import java.io.*;
import java.net.*;

class myServer{
   static int PORT = 9999;

   public static void main(String argv[]) throws Exception{
      String clientS;
      String resultS;

      //set up a serverSocket to monitor a port
      ServerSocket welcomeSocket = new ServerSocket(PORT);

      //server runs until killed
      while (true){

         //when the serverSocket is contacted it returns a socket
         //to handle the communication with the client 
         Socket connectionSocket = welcomeSocket.accept();

         //getInputStream() returns an input stream from the socket
         //inFromClient will return anything the client writes into
         //the socket
         BufferedReader inFromClient =
              new BufferedReader(new InputStreamReader(
              connectionSocket.getInputStream()));

         //outToClient is an output stream and anything we write into 
         //outToClient will be written to the socket and will be sent
         //to the client
         DataOutputStream outToClient = new DataOutputStream(
            connectionSocket.getOutputStream());

         //Here is how you can write something to the client
         outToClient.writeBytes("What is your name? ");

         //Here is how you get input from the client
         clientS = inFromClient.readLine();
         outToClient.writeBytes("Pleased to meet you " + clientS);


         //Here is how you close the connection
         connectionSocket.close();
      }//while(true) loop
   }//main
}//myServer
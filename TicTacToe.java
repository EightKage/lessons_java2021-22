package lesson;
import java.util.Scanner;

public class TicTacToe {

	public static void main(String[] args) {
		
		Scanner inn = new Scanner(System.in);
				
		int[][]t= new int[4][4];
		
		int flag = 0;
		int c= 0; // cnt counter
		int i= 0; 
		int j= 0; 
		int n= 0; 
		int k= 0; 
		int x= 0; 
		int y= 0; 
		int w= 0; 
		int in= 0; 
		int input= 0; 
		double r= 0.0; 
		boolean cflag= true; 
		boolean hflag= true; 
		boolean loop= true;
		String enter= ""; 
		Findwinner win= new Findwinner();
		w = win.winner(t);
		
		do
		{		
			cls();
			//reset variables
			for(i=0;i<=3;i++)
			{
				for (j=0;j<=3;j++)
				{
					t[i][j]= 0;
				}
			}
			
			System.out.println("TicTacToe Game");
			System.out.println("By:Nnamdi Onyemelukwe");
			System.out.println();
			//displaying the board
			System.out.println("The Game Board:");
			System.out.println(); 
			display(t);
			System.out.println();
			
			System.out.println("Welcome to the Main Menu");
			System.out.println();
			System.out.println("1-> Play TicTacToe");
			System.out.println("2-> Quit");
			System.out.println();
			System.out.print("Enter your option (1-2): ");
			try
			{
				in= inn.nextInt();
			}
			catch (Exception err)
			{
				System.out.println();
				System.out.println("Invalid Input");
			}
			inn.nextLine();
			switch (in)
			{
			case 1: 
				c= 0;
				do 
				{
					cflag= true;
					hflag= true;
					cls();
					System.out.println("Play TicTacToe");
					System.out.println("By:Nnamdi Onyemelukwe");
					System.out.println();
					System.out.println("The Current Board: ");
					System.out.println();
					do 
					{
						// checking for winning move
						if(c ==0 ) {
							t[1][1] = -1;
							c++;
							break;
							
						}
						if( c == 2 && t[2][2] == 0) {
							t[2][2] = -1;
							c++;
							break;
							
						}
						
						t[0][0] = -2;
						t[0][3] = 0;
						w = win.winner(t);
						if(t[0][3] != 0) {
							x = (t[0][3]-1)/3 +1;
							y = (t[0][3]-1) % 3 +1;
							t[x][y] = -1;
							c++;
							flag = 1;
							break;
						}
						//  blocking move
						t[0][0] = 2;
						t[0][3] = 0;
						w = win.winner(t);
						if(t[0][3] != 0) {
							x = (t[0][3]-1)/3 +1;
							y = (t[0][3]-1) % 3 +1;
							t[x][y] = -1;
							flag = 1;
							c++;
							break;
						}
					// random move	
						r= Math.random();
						k= (int)(r*9+1);
						x= (k-1)/3+1;
						y= ((k-1)%3+1);
						//calculations for x and y
						if (t[x][y]==0)
						{
							t[x][y]= -1;
							c++;
							cflag = false;
							break;
						}
					}while (cflag=true);
					display(t);
					System.out.println();
					
					if (c==9)
					{
						System.out.println();
						System.out.println("Tie Game!");
						System.out.println();
						System.out.println("Press enter for the main menu");
						enter= inn.nextLine();
						loop= false;
						break;
					}
					t[0][0]= -3;
					w=win.winner(t);
					if(w==-3) {
						System.out.print("I have won - machine over man!");
						System.out.println();
						System.out.println("Press enter for the main menu");
						enter= inn.nextLine();
						break;
					}
					do //human loop
					{
						System.out.print("Make a Move: ");
						System.out.println();
						enter= inn.nextLine();
						try
						{
							n= Integer.parseInt(enter);
						}
						catch (Exception err)
						{
							System.out.println("ERROR! Invalid Move");
							n= 10;
						}
						if (n>=1 && n<=9)
						{
							x= (n-1)/3+1;
							y= ((n-1)%3+1);
							if (t[x][y]==0)
							{
								t[x][y]= 1;
								c++;
								hflag= false;
								break;
							}
						}
					}while (hflag=true);
					
					if (c==9)
					{
						c= 0;
						System.out.println("Tie Game!");
						System.out.println();
						System.out.println("Press enter for the main menu");
						enter= inn.nextLine();
						loop= false;
						break;
					}
					
					t[0][0]= 3;
					w=win.winner(t);
					if(w==3) {
						System.out.print("I have won - man over machine!");
						System.out.println();
						System.out.println("Press enter for the main menu");
						enter= inn.nextLine();
						break;
					}
				}while (loop=true);
			case 2:
				cls();
				System.out.println("Thank you for using my program");
				break;
			default:
				cls();
				System.out.println("ERROR! Your choice must be a value betwee"
						+ "n 1 and 8");
				System.out.println();
				System.out.println("Press enter to continue");
				enter= inn.nextLine();
				break;
			}
		}while (in != 2);
	}

	public static void cls() 
	{
		for(int i=1;i<=50;i++)
        {
            System.out.println();
        }
	}
	public static void display(int[][]t)
	{
		for (int i=1;i<=9;i++)
		{
			int x= (i-1)/3+1;
			int y= ((i-1)%3+1);
			if (t[x][y]==0)
			{
				System.out.printf("%-10d",i);
			}
			if (t[x][y]==-1)
			{
				System.out.printf("%-10s","X");
			}
			if (t[x][y]==1)
			{
				System.out.printf("%-10s","O");
			}
			if (i%3==0)
			{
				System.out.println();
			}
		}
	}
}
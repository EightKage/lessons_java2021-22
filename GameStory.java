package lesson;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class GameStory {

public static int treasure = 0;
public static int end = 0;

	public static void main(String[] args) throws FileNotFoundException {
		menu();
	}
	public static void menu() throws FileNotFoundException{
		Scanner nnamdi = new Scanner(System.in);
		//ints
		int a= 0; //ASCII value
		int i= 0; //loop variable
		int cnt= 0; //count
		int in= 0; //switch\
		//strings
		String enter= "";
		String input= "";
		String output= "";
		String [] [] T = new String [100][4];
		String [] d = new String [6];
		int c = 0;
		int flag = 0;

		//characters
		char x= ' ';
		//boolean
	
		boolean loop= true;
		do
		{
			cls();
			//title credits
			System.out.println("GameStory Program");
			System.out.println("By: Nnamdi Onyemelukwe");
			System.out.println();
			//main menu
			System.out.println("Welcome to the Main Menu");
			System.out.println();
			System.out.println("1-> Play the Game");
			System.out.println("2-> Back Story");
			System.out.println("3-> Quit");
			System.out.println();
			System.out.print("Enter your option (1-3): ");
			enter= nnamdi.nextLine();
			try
			{
				in= Integer.parseInt(enter);
			}
			catch (Exception err)
			{
				in= 4;
			}
			switch (in)
			{
			case 1: 
				//Enter Encryption Cypher
				loop= true;
				do
				{
					cls();
					System.out.println("Play the Game");
					System.out.println("By: Nnamdi Onyemelukwe");
					System.out.println();
					
					enter= nnamdi.nextLine();
					if (enter.equals("/"))
					{
						break;
					}
					start();
				

					
					
				}while (loop = true);
					
					
			case 2:
				loop= true;
				do
				{
					cls();
					System.out.println("Back Story");
					System.out.println("By:Nnamdi Onyemelukwe");
					System.out.println();
					System.out.println("In this section you will be able to ");
					System.out.println("Load Data");
					System.out.println(" ");
					System.out.println("Loading data carefullly");
					File fin = new File("story.txt");
					Scanner filein = new Scanner(fin);
					
					c= 0;
					flag = 0;
					do {
						try {
							
							c++;
							d[c] = filein.nextLine();
						}
						catch(Exception err) {
							c--;
							flag= 1;
							}
					}while(flag==0);
					
					filein.close();

					
					
					for(i=1; i<=cnt; i++) {
						System.out.println(d[i]);
						if(i/20==i/20.0) {
							System.out.println();
							System.out.println("press enter to continue reading");
							enter = nnamdi.nextLine();
							cls();

						}
					}
					System.out.println("Loading is complete: Click enter for the menu");
					
					enter = nnamdi.nextLine();							
					break;
						
				}while (loop=true);
			
			case 3:
				//Quit
				cls();
				System.out.println("Thank you for using my program! Have a nice day!");
				break;
			default:
				cls();
				System.out.println("ERROR! Your choice must be a value between 1 and 4");
				System.out.println();
				System.out.println("Press enter to continue");
				enter= nnamdi.nextLine();
				break;
			}
		}while (in!=3);
		nnamdi.close();
	}

	
			public static void start() throws FileNotFoundException{
		cls();
		Scanner in = new Scanner(System.in);
		int input = 0;
		String enter = "";
		do {
			System.out.println("Story");
			System.out.println("This is the begining of your long voyage, choose your path wisely!");
			System.out.println("");
			System.out.println("1-> Go South");
			System.out.println("2-> Go East");
			System.out.println();
			System.out.print("Enter your option (1-2): ");
			try {
				enter = in.nextLine();
				System.out.println();
				input = Integer.parseInt(enter);
			}
			catch(Exception err) {
				input = 3;
				if(enter.contentEquals ("/")) {
					return;
				}
			}if(input == 2) {
				BridgerLand();
			}
			if(input == 1) {
				Boss2();
			}
			
			
			



			
		}while(input != 10);
		}
		public static void end() throws FileNotFoundException{
			cls();
			Scanner in = new Scanner(System.in);
			int input = 0;
			String enter = "";
			do {
				System.out.println("Story");
				System.out.println(treasure);
				if(treasure == 2) {
					System.out.println("CONGRATS YOU MADE IT!");
					System.out.println();
					System.out.println("Press enter to continue");
					enter= in.nextLine();
					break;

				}
				else {
					System.out.println("You did not make it with 2 bannana custards so you have to get sent back :( ");
					System.out.println("Press enter to continue");

				}
				try {
					enter = in.nextLine();
					System.out.println();
					input = Integer.parseInt(enter);
				}
				catch(Exception err) {
					input = 3;
					if(enter.contentEquals ("/")) {
						return;
					}
				}
				
				
				
			


				
			}while(input != 10);
		}
			public static void Boss1() throws FileNotFoundException{
				cls();
				Scanner in = new Scanner(System.in);
				int input = 0;
				String enter = "";
				do {
					System.out.println("Story");
					System.out.println("You have encountered the first rookie liuteniut babbon, he throws a bananna at you and misses. While he is distracted choose your path ");
					System.out.println("");
					System.out.println("1-> Go South");
					System.out.println("2-> Go East");
					System.out.println();
					System.out.print("Enter your option (1-2): ");
					try {
						enter = in.nextLine();
						System.out.println();
						input = Integer.parseInt(enter);
					}
					catch(Exception err) {
						input = 3;
						if(enter.contentEquals ("/")) {
							return;
						}
					}if(input == 1) {
						treasure ++;
						hut3();
					}
					if(input == 1) {
						hut2();
						treasure ++;

					}
					
					
					



					
				}while(input != 10);
			}
				public static void Boss2() throws FileNotFoundException{
					cls();
					Scanner in = new Scanner(System.in);
					int input = 0;
					String enter = "";
					do {
						System.out.println("Story");
						System.out.println("You ran into the first challenger, its a BANNANA PEEL! ... you walked across it and made it through. Choose your next path.");
						System.out.println("");
						System.out.println("1-> Go South");
						System.out.println();
						System.out.print("Your option is 1: ");
						try {
							enter = in.nextLine();
							System.out.println();
							input = Integer.parseInt(enter);
						}
						catch(Exception err) {
							input = 3;
							if(enter.contentEquals ("/")) {
								return;
							}
						}if(input == 1) {
							Boss3();
						}
						if(input == 2) {
							treasure ++;

							hut2();
						}
						
						
						
						



						
					}while(input != 10);
				}
					public static void Boss3() throws FileNotFoundException{
						cls();
						Scanner in = new Scanner(System.in);
						int input = 0;
						String enter = "";
						do {
							System.out.println("Story");
							System.out.println("You have now come across the the Petty Captin of the Babbons, he throws multiple Bannanas at you and you drop your treasure :( ");
							System.out.println("");
							System.out.println("1-> Go South");
							System.out.println("2-> Go East");
							System.out.println();
							System.out.print("Your option is 1: ");
							try {
								enter = in.nextLine();
								System.out.println();
								input = Integer.parseInt(enter);
							}
							catch(Exception err) {
								input = 3;
								if(enter.contentEquals ("/")) {
									return;
								}
							}if(input == 1) {
								treasure ++;

								hut4();
								
							}
							
							
							



							
						}while(input != 10);
					}
						public static void Boss4() throws FileNotFoundException{
							cls();
							Scanner in = new Scanner(System.in);
							int input = 0;
							String enter = "";
							do {
								System.out.println("Story");
								System.out.println("You have now come across the Vice General Babbon, he throws multiple Bannanas at you and you drop your treasure :( ");
								System.out.println("");
								System.out.println("1-> Go South");
								System.out.println("2-> Go East");
								System.out.println();
								System.out.print("Enter your option (1-2): ");
								try {
									enter = in.nextLine();
									System.out.println();
									input = Integer.parseInt(enter);
								}
								catch(Exception err) {
									input = 3;
									if(enter.contentEquals ("/")) {
										return;
									}
								}if(input == 1) {
									treasure ++;

									hut5();
								}
								if(input == 2) {
									BridgerLand2();
								}
								
								
								



								
							}while(input != 10);
						}
							public static void Boss5() throws FileNotFoundException{
								cls();
								Scanner in = new Scanner(System.in);
								int input = 0;
								String enter = "";
								do {
									System.out.println("");
									System.out.println(" You have now come across the the General of the Babbons, he throws multiple Bannanas at you and you drop your treasure :(  ");
									System.out.println("");
									System.out.println("1-> Go East");
									System.out.println();
									System.out.print("Your option is 1: ");
									try {
										enter = in.nextLine();
										System.out.println();
										input = Integer.parseInt(enter);
									}
									catch(Exception err) {
										input = 3;
										if(enter.contentEquals ("/")) {
											return;
										}
									}if(input == 1) {
										treasure ++;

										hut5();
									}
									
									
									



									
								}while(input != 10);
							}
								public static void Boss6() throws FileNotFoundException{
									cls();
									Scanner in = new Scanner(System.in);
									int input = 0;
									String enter = "";
									do {
										System.out.println("Story");
										System.out.println(".You have now come across the the King of the Babbons, he throws multiple Bannanas at you and you drop All your treasure :( ");
										System.out.println("");
										System.out.println("1-> Go East");
										System.out.println();
										System.out.print("Your option is 1: ");
										try {
											enter = in.nextLine();
											System.out.println();
											input = Integer.parseInt(enter);
										}
										catch(Exception err) {
											input = 3;
											if(enter.contentEquals ("/")) {
												return;
											}
										}if(input == 1) {
											end();
										}
										
										
										



										
									}while(input != 10);
								}
									public static void hut() throws FileNotFoundException{
										cls();
										Scanner in = new Scanner(System.in);
										int input = 0;
										String enter = "";
										do {
											System.out.println("Story");
											System.out.println("You have reached the bannana custard desert, and it has been stored in your invetory! continue to collect to acces the Babbon gate at the end.");
											System.out.println("");
											System.out.println("1-> Go South");
											System.out.println("2-> Go East");
											System.out.println();
											System.out.print("Enter your option (1-2): ");
											try {
												enter = in.nextLine();
												System.out.println();
												input = Integer.parseInt(enter);
											}
											catch(Exception err) {
												input = 3;
												if(enter.contentEquals ("/")) {
													return;
												}
											}if(input == 1) {
												BridgerLand1();
											}
											if(input == 2) {
												Boss2();
											}
											
											
											
											
											
											



											
										}while(input != 10);
									}
										
											public static void hut2() throws FileNotFoundException{
												cls();
												Scanner in = new Scanner(System.in);
												int input = 0;
												String enter = "";
												do {
													System.out.println("Story");
													System.out.println("You have reached the bannana custard desert, and it has been stored in your invetory! continue to collect to acces the Babbon gate at the end.");
													System.out.println("");
													System.out.println("1-> Go South");
													System.out.println("2-> Go East");
													System.out.println();
													System.out.print("Enter your option (1-2): ");
													try {
														enter = in.nextLine();
														System.out.println();
														input = Integer.parseInt(enter);
													}
													catch(Exception err) {
														input = 3;
														if(enter.contentEquals ("/")) {
															return;
														}
													}if(input == 1) {
														treasure --;
														Boss4();
													}
													if(input == 1) {
														BridgerLand1();
													}
													
													
													



													
												}while(input != 10);
											}
												public static void hut3() throws FileNotFoundException{
													cls();
													Scanner in = new Scanner(System.in);
													int input = 0;
													String enter = "";
													do {
														System.out.println("Story");
														System.out.println("You have reached the bannana custard desert, and it has been stored in your invetory! continue to collect to acces the Babbon gate at the end.");
														System.out.println("");
														System.out.println("1-> Go South");
														System.out.println("2-> Go East");
														System.out.println();
														System.out.print("Enter your option (1-2): ");
														try {
															enter = in.nextLine();
															System.out.println();
															input = Integer.parseInt(enter);
														}
														catch(Exception err) {
															input = 3;
															if(enter.contentEquals ("/")) {
																return;
															}
														}if(input == 1) {
															treasure--;
															Boss5();
														}if(input == 2) {
															treasure --;
															Boss4();
														}
														
														



														
													}while(input != 10);
												}
													public static void hut4() throws FileNotFoundException{
														cls();
														Scanner in = new Scanner(System.in);
														int input = 0;
														String enter = "";
														do {
															System.out.println("Story");
															System.out.println("You have reached the bannana custard desert, and it has been stored in your invetory! continue to collect to acces the Babbon gate at the end.");
															System.out.println("");
															System.out.println("1-> Go South");
															System.out.println();
															System.out.print("Your option is 1: ");
															try {
																enter = in.nextLine();
																System.out.println();
																input = Integer.parseInt(enter);
															}
															catch(Exception err) {
																input = 3;
																if(enter.contentEquals ("/")) {
																	return;
																}
															}if(input == 1) {
																end();
															}
															
															
															



															
														}while(input != 10);
													}
														
														public static void hut5() throws FileNotFoundException{
															cls();
															Scanner in = new Scanner(System.in);
															int input = 0;
															String enter = "";
															do {
																System.out.println("Story");
																System.out.println("You have reached the bannana custard desert, and it has been stored in your invetory! continue to collect to acces the Babbon gate at the end.");
																System.out.println("");
																System.out.println("1-> Go East");
																System.out.println();
																System.out.print("Your option is 1: ");
																try {
																	enter = in.nextLine();
																	System.out.println();
																	input = Integer.parseInt(enter);
																}
																catch(Exception err) {
																	input = 3;
																	if(enter.contentEquals ("/")) {
																		return;
																	}
																}if(input == 1) {
																	treasure--;
																	Boss6();
																}
																
																
																



																
															}while(input != 10);
														}
															public static void BridgerLand() throws FileNotFoundException{
																cls();
																Scanner in = new Scanner(System.in);
																int input = 0;
																String enter = "";
																do {
																	System.out.println("Story");
																	System.out.println("You have gotten to the Bridgerland where you can pass peacefully with no distractions, but hurry you might have unwanted guests!");
																	System.out.println("");
																	System.out.println("1-> Go East");
																	System.out.println("2-> Go South");
																	System.out.println();
																	System.out.print("Enter your option (1-2): ");
																	try {
																		enter = in.nextLine();
																		System.out.println();
																		input = Integer.parseInt(enter);
																	}
																	catch(Exception err) {
																		input = 3;
																		if(enter.contentEquals ("/")) {
																			return;
																		}
																	}if(input == 1) {
																		treasure ++;

																		hut();
																	}
																	if(input == 2) {
																		treasure ++;

																		hut2();
																	}
																	
																	
																	



																	
																}while(input != 10);
															}
																public static void BridgerLand1() throws FileNotFoundException{
																	cls();
																	Scanner in = new Scanner(System.in);
																	int input = 0;
																	String enter = "";
																	do {
																		System.out.println("Story");
																		System.out.println("You have gotten to the Bridgerland where you can pass peacefully with no distractions, but hurry you might have unwanted guests!");
																		System.out.println("");
																		System.out.println("1-> Go South");
																		System.out.println("2-> Go East");
																		System.out.println();
																		System.out.print("Enter your option (1-2): ");
																		try {
																			enter = in.nextLine();
																			System.out.println();
																			input = Integer.parseInt(enter);
																		}
																		catch(Exception err) {
																			input = 3;
																			if(enter.contentEquals ("/")) {
																				return;
																			}
																		}if(input == 1) {
																			BridgerLand2();
																		}
																		if(input == 2) {
																			treasure--;
																			Boss3();
																		}
																		
																		
																		



																		
																	}while(input != 10);
																}
																	public static void BridgerLand2() throws FileNotFoundException{
																		cls();
																		Scanner in = new Scanner(System.in);
																		int input = 0;
																		String enter = "";
																		do {
																			System.out.println("Story");
																			System.out.println("You have gotten to the Bridgerland where you can pass peacefully with no distractions, but hurry you might have unwanted guests!");
																			System.out.println("");
																			System.out.println("1-> Go South");
																			System.out.println("2-> Go East");
																			System.out.println();
																			System.out.print("Enter your option (1-2): ");
																			try {
																				enter = in.nextLine();
																				System.out.println();
																				input = Integer.parseInt(enter);
																			}
																			catch(Exception err) {
																				input = 3;
																				if(enter.contentEquals ("/")) {
																					return;
																				}
																			}if(input == 1) {
																				treasure --;
																				Boss6();
																			}
																			if(input == 2) {
																				treasure ++;

																				hut4();
																			}
																			
																			
																			



																			
																		}while(input != 10);
		
	}
			
		
		public static void cls()
	{
		for(int i=1;i<50;i=i+1)
		{
			System.out.println();
		}
	}
}
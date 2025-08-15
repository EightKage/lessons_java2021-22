package lesson;
import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;
@SuppressWarnings("unused")
public class Hw8_280 {	 
	public static Scanner keyboard;
	public static Scanner graph;
	
	//Write a DFS function
	public static void DFS(int[][] G, int v, int[] visited){
	   //mark v as visited
	   visited[v] = 1;	
		
	   for (int w = 0; w < visited.length; w++) {
		   if (G[v][w] == 1 && visited[w] == 0 ){
			   DFS(G, w, visited);
		   }
		   
	   }
		   
	
	}
	//   see recursive code from class
	
		public static void main(String[] args) throws Exception{
			keyboard = new Scanner(System.in);
			graph = new Scanner(new File ("graph.txt"));
			int g = 0;
			
			while(g < 5) {
				boolean isconnected = true;
				int vertices = graph.nextInt();
				int edges = graph.nextInt();
				
				int a = 0;
				int b = 0;
				int [][] G = new int [vertices][vertices];
				int [] visited = new int [vertices];
				for (int n = 0; n < vertices; n++) {
					visited[n] = 0;
				}
				for (int i=0; i<edges; i++) {
					a = graph.nextInt();
					b = graph.nextInt();
					
					G [a][b] = 1;
					G [b][a] = 1;
					
				}
				DFS(G, 0, visited);
				for (int i = 0; i < vertices; i++) {
					if(visited[i] == 0) {
						isconnected = false;
						System.out.println("Graph " + (g+1) + " is disconnected");
						break;
					}
				}
				if(isconnected == true) {
					System.out.println("Graph" + (g+1) + " is disconnected");
				}
				g++;
			}
			
		}
	   

	

}

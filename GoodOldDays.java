package lesson;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class GoodOldDays {
	public static void main(String[] args)throws FileNotFoundException{
		File List = new File("pride-and-prejedice.txt");
		Scanner Scan = new Scanner(List);
		File endWordFile = new File("stop_words.txt");
		Scanner endScan = new Scanner(endWordFile);
		
		int word_freq[] = new int[100000];
		String words[] = new String[100000];
		
		int dummyInt = 0;
		String dummyString = 0;
		
		String[] endWords = new String[1000];
		int endNum = 0;
		String line = endScan.nextLine();
		Scanner stringScan = new Scanner (line);
		stringScan.useDelimiter(",");
		
		while(stringScan.hasNext()) {
			endWords[endNum] = stringScan.next();
			endNum++;
			
		}
		String word = "";
		int wordNum = 0;
		boolean stopCheck = false;
		boolean multiple = false;
		Scanner singleScan = new Scanner(line);
		
		while(Scan.hasNext()) {
			line = Scan.nextLine();
			singleScan = new Scanner(line);
			
		while(singleScan.hasNext()) {
			stopCheck = false;
			multiple = false;
			word = singleScan.next();
			String holdWord = "";
			char character = ' ';
			int ascii;
			
			for(int b = 0; b < word.length(); b++) {
				character = word.charAt(b);
				ascii = (int) character;
				if((ascii >= 97 && ascii <=122) || (ascii >= 65 && ascii <= 90)){
					holdWord = holdWord + character;
				}
				holdWord.toLowerCase();
			}
			word = holdWord;
			if(word.length() > 1) word = word.toLowerCase();
			
			for(int k = 0; k <= endNum; k++) {
				if(word.equals(endWords[k])) stopCheck = true;
			}
			if(stopCheck != true) {
				for(int m = 0; m <= wordNum; m++) {
					if(word.contentEquals(words[m])) {
						word_freq[m]++;
						multiple = true;
						break;
					}
				}
				if(multiple != true) {
					words[wordNum] = word;
					word_freq[wordNum] = 1;
					wordNum++;
				}
			}
			
		}
		}
		
		for(int j = 0; j < wordNum; j++) {
			for(int i 0; i < wordNum - 1; i++) {
				if(word_freq[i] > word_freq[i+1] && word_freq[i] > 1) {
					
				}
			}
		}
	
				
	}
}


    
    

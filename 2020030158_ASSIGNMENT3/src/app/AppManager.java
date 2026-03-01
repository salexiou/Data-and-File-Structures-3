package app;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import counters.ComparisonNum;
import counters.NodeAccesses;
import structure.BTree;

public class AppManager {
	
	protected Utility util = new Utility();
	
	public AppManager() {
		
	}
	
	protected void addFileToStructure(Scanner ms,BTree<String, LinkedList<String>> Btree) {
		

    	File file = new File(util.getFilePath(ms));
    	
		try (BufferedReader br = new BufferedReader(new FileReader(file))) {
		    int i;
		    int numOfSpaces = 0;
		    int charPosition = 0;
		    StringBuilder wordBuilder = new StringBuilder();
		    
		    while ((i = br.read()) != -1) {
		        char character = (char) i;          // converting integer to char
		        
		        if(Character.isWhitespace(character)) {
		            numOfSpaces++;
		        }
		        
		        if (!Character.isWhitespace(character)) {
		            wordBuilder.append(character);
		        } else if(wordBuilder.length() != 0) {
		            String word = wordBuilder.toString();
		            LinkedList<String> searchWord = Btree.search(word, 0, 0);
		            if (searchWord == null) {
		                searchWord = new LinkedList<>();
		                Btree.insert(word, searchWord, 0, 0);
		            }
		            searchWord.add("File: " + file.getName() + ", position: " + charPosition);
		            charPosition += word.length() + numOfSpaces;
	                numOfSpaces = 0;
		            wordBuilder.setLength(0); // Reset the StringBuilder for the next word
		        }
		    }
		    util.resetCounters();
		    System.out.println("The file : " + file.getName() + " was added to the structure successfully.\n");
		} catch (FileNotFoundException e) {
		    System.out.println("File : " + file.getName() + " was not found.\n");
		} catch (IOException e) {
		    System.out.println("Error reading the file : " + file.getName() + ".\n");
		}
    }

	
	protected void SearchForWord(Scanner ms,BTree<String, LinkedList<String>> Btree) {
		
		if(Btree == null) {
			System.out.println("The Dictionary is empty! ( No files added/Please Insert A file first(Option 1) )\n");
			return;
		}
		
		
		LinkedList<String> results = new LinkedList<>(); 
		
		System.out.println("Please Insert the word you want to search : ");
		
		String word = ms.nextLine();
		
		
		if(Btree.search(word,0,0) != null) {
				util.resetCounters(); // reset counters because the were used above 
				results.addAll(Btree.search(word,0,0)) ;
			}		
		if(!results.isEmpty()) {
			System.out.println("The word '" + word + "' was found after " + NodeAccesses.getCount(0) + " node accesses, " + ComparisonNum.getCount(0)
			+ " comparisons with keys in the following places : \n");
			for(int i = 0; i < results.size(); i++) {
				System.out.println(results.get(i));
			}
			System.out.println("\n");
		}else {
			System.out.println("The word '" +word+"' was not found on any file!\n");
		}	
        util.resetCounters();

	}
	
	protected void SearchForWordsInInitFile(List<LinkedList<String>> wordsToSearch,BTree<String, LinkedList<String>> Btree) {
		
		LinkedList<String> wordsTxt1 = wordsToSearch.get(0);
		LinkedList<String> wordsTxt2 = wordsToSearch.get(1);
		
		LinkedList<String> allWords = new LinkedList<>();
		
		allWords.addAll(wordsTxt1);
		allWords.addAll(wordsTxt2);
		
		Collections.shuffle(allWords);
	
		for(int j = 0 ; j < allWords.size(); j++) {
			Btree.search(allWords.get(j),j,j); 
		}
		
		util.printStats(NodeAccesses.getCounters(), ComparisonNum.getCounters(), Btree.getLeafOrder());
		util.resetCounters();

	}
}

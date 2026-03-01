package app;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

import counters.ComparisonNum;
import counters.NodeAccesses;
import structure.BTree;

public class Utility {
	
	public Utility() {
		
	}
	
	protected void printMenu() {
	    System.out.println("============================================================================");
		System.out.println("------------------------------ Main Menu -----------------------------------");
	    System.out.println("============================================================================");
		System.out.println("1. Insert File so that it can be added to the structure ....................");
		System.out.println("2. Give a word to see in which file(s)/position(s) it appears ..............");
		System.out.println("3. View results after searching for 100 random words in a,b txt files ......");
		System.out.println("4. View the Main Menu again ................................................");
		System.out.println("5. Terminate the App .......................................................");
	    System.out.println("============================================================================");
	    System.out.println("                                                                            ");

	}
	
	protected String getFilePath(Scanner ms) {
		
		String filePath = null ;
		
		System.out.println("\nPlease insert the path of the file : ");
		
		filePath = ms.nextLine();

		return filePath;
		
	}
	
	public BTree<String,LinkedList<String>> createTree(int leafOrder) {
		
		BTree<String, LinkedList<String>> newTree = new BTree<>(leafOrder);

		return newTree;

	}
	
	protected void addInitFiles(BTree<String, LinkedList<String>> Btree) {
	 
		String[] InitFileNames = {"1.txt", "2.txt"};

	    for (int k = 0; k < InitFileNames.length; k++) {

	    	File file = new File("./"+InitFileNames[k]);
	    	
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
			            LinkedList<String> searchWordValue = Btree.search(word, 0, 0);
			            if (searchWordValue == null) {
			            	searchWordValue = new LinkedList<>();
			                Btree.insert(word, searchWordValue, 0, 0);
			            }
			            searchWordValue.add("File: " + file.getName() + ", position: " + charPosition);
			            charPosition += word.length() + numOfSpaces;
		                numOfSpaces = 0;
			            wordBuilder.setLength(0); // Reset the StringBuilder for the next word
			        }
			    }
			    resetCounters();
			    System.out.println("The file : " + InitFileNames[k] + " was added to the structure successfully.\n");
			} catch (FileNotFoundException e) {
			    System.out.println("File : " + InitFileNames[k] + " was not found.\nHint: File must be in the projects path!");
			} catch (IOException e) {
			    System.out.println("Error reading the file : " + InitFileNames[k] + ".\n");
			}
	    }
	}
	
	protected List<LinkedList<String>> getWordsFromInitFiles() {

	    String[] initFileNames = {"1.txt", "2.txt"};
	    int wordsToSave = 50;

	    LinkedList<String> allWords1 = new LinkedList<>();
	    LinkedList<String> allWords2 = new LinkedList<>();

	    for (int i = 0; i < initFileNames.length; i++) {
	        File file = new File("./" + initFileNames[i]);

	        try (Scanner scanner = new Scanner(file)) {
	            while (scanner.hasNext()) {
	                String word = scanner.next();
	                if (i == 0) {
	                    allWords1.add(word);
	                } else if (i == 1) {
	                    allWords2.add(word);
	                }
	            }
	            scanner.close();
	        } catch (FileNotFoundException e) {
	            System.out.println("File: " + file.getName() + " was not found.\n");
	        }
	    }
	    LinkedList<String> randomWords1 = getRandomWords(allWords1, wordsToSave);
	    LinkedList<String> randomWords2 = getRandomWords(allWords2, wordsToSave);

	    List<LinkedList<String>> randomWordsList = new ArrayList<>();
	    randomWordsList.add(randomWords1);
	    randomWordsList.add(randomWords2);

	    return randomWordsList;
	}

	protected LinkedList<String> getRandomWords(LinkedList<String> allWords, int wordsToSave) {
	    LinkedList<String> randomWords = new LinkedList<>();
	    Random random = new Random();

	    // Check if there are enough unique words in the list
	    if (allWords.size() < wordsToSave) {
	        System.out.println("Not enough unique words available.");
	        return randomWords;
	    }

	    // Create a set to track unique words
	    Set<String> uniqueWords = new HashSet<>();

	    while (randomWords.size() < wordsToSave) {
	        int randomIndex = random.nextInt(allWords.size());
	        String randomWord = allWords.get(randomIndex);

	        // Add the word to randomWords if it is unique
	        if (!uniqueWords.contains(randomWord)) {
	            randomWords.add(randomWord);
	            uniqueWords.add(randomWord);
	        }

	        // Remove the word from allWords regardless of uniqueness
	        allWords.remove(randomIndex);

	        // Break the loop if all unique words have been obtained
	        if (uniqueWords.size() == wordsToSave) {
	            break;
	        }
	    }

	    return randomWords;
	}

	
	protected void printStats(long[] numOfNodeAccess,long[] numOfComparisons,int order) {
		
		String avgAcs = averageCalculator(numOfNodeAccess);
		String avgCmp = averageCalculator(numOfComparisons);
		
		System.out.println("===================================================");
		System.out.println("||          		Order " + order +"	\t  ||");
		System.out.println("===================================================");
		System.out.println("|| Average Node Accesses  |" + "| Average Comparisons  ||"+"\n||\t  " 
							+avgAcs + "	          ||	    "+avgCmp+ "\t  ||");
		System.out.println("===================================================");
		System.out.println("\n");
		
	}
	
	
	protected String averageCalculator(long[] arrayOfNumbers) {
			
			long x = 0;
			
			for(int i = 0 ; i < arrayOfNumbers.length; i++) {
				x += arrayOfNumbers[i];
			}
			float y = ((float)x)/arrayOfNumbers.length;
	
			return String.format("%.2f",y);
		}
	
	protected void resetCounters() {
		
		for(int i = 0 ; i < NodeAccesses.getCounters().length; i++) {
				NodeAccesses.resetCounter(i);
		}
		
		for(int i = 0 ; i < ComparisonNum.getCounters().length; i++) {
			ComparisonNum.resetCounter(i);
		}
	}
}
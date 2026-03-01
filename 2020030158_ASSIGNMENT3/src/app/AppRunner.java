package app;

import java.io.IOException;
import java.util.LinkedList;
import java.util.Scanner;

import structure.BTree;

public class AppRunner {

	public static void main(String[] args) throws IOException {
		
		AppManager app = new AppManager();
		Utility util = new Utility();
		
		Scanner ms = new Scanner(System.in);
		
		int[] initLeafOrders = {10,20};
		BTree<String, LinkedList<String>> BtreeOrder10 = util.createTree(initLeafOrders[0]);
		BTree<String, LinkedList<String>> BtreeOrder20 = util.createTree(initLeafOrders[1]);
		util.addInitFiles(BtreeOrder10);
		util.addInitFiles(BtreeOrder20);
		
		BTree<String, LinkedList<String>> UsersBTree = null;
		
		util.printMenu();

		int option = 0;
		boolean checkForExit = false;
		boolean checkForDictionary = false;
		do {
			
			System.out.println("Please Enter your option :");
			
			option = ms.nextInt();
	        ms.nextLine();
				
			switch(option) {
			
			case 1:
				if(checkForDictionary == false) {
					System.out.println("\nPlease Enter The Order Of The Dictionary (B+Tree): ");
					int order = ms.nextInt();
					ms.nextLine();
					UsersBTree = util.createTree(order);
					checkForDictionary = true;
				}
				app.addFileToStructure(ms, UsersBTree);
				break;
			
			case 2:
				app.SearchForWord(ms,UsersBTree);
				break;
				
			case 3:						
				app.SearchForWordsInInitFile(util.getWordsFromInitFiles(),BtreeOrder10);
				app.SearchForWordsInInitFile(util.getWordsFromInitFiles(),BtreeOrder20);
				break;
			
			case 4:
				util.printMenu();
				break;
				
			case 5:
				System.out.println("\n\nThanks for using the program.");
				checkForExit = true;	
				break;
					
			default:
			    System.out.println("Invalid option. Please try again.\n");
				continue;
			}

		}while(checkForExit != true);
		
		ms.close();
	}

}

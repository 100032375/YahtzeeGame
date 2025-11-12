import java.util.Scanner;

public class YahtzeeGame {
	// instance variables
	private int numRounds = 13;
	private yahtzeedice gamedice = new yahtzeedice();
	
	
	// instance methods
	public void startGame() {
		// Welcome the user
		System.out.println("welcome to Yahtzee!");
		
		Scanner s = new Scanner(System.in);
		playRound(s);
		s.close();
		
		
		// if you need to read input in other methods
		// don't create multiple scanner objects
		// instead, pass the Scanner object as a parameter
		
		
	}
	
	public void playRound(Scanner s) {
		int rollsMade = 1;
		String in;
		boolean[] hold = new boolean[5];
		printRoll();
		do {
			
			System.out.print("Would you like to reroll? (y/n) ");
			
			rollsMade++;
			in = s.nextLine();
			if (in.equals("n")) {
				break;
			}
			
			System.out.print("Enter the sequence for the dice you want to hold or not");
			String sequence = s.nextLine();
			
			for (int i = 0 ; i < 5; i ++) {
				if (i < sequence.length() && sequence.charAt(i) == 'y') {
					hold[i] = true;
					System.out.println("held");
				}
				else {
					hold[i] = false;
					System.out.println("dropped");
				}
			}
			gamedice.hold(hold);
			printRoll();
		} while(rollsMade <= 3);
		
		
		
		
	}
	
	private void printRoll() {
		System.out.print("Here is your roll: ");
		int[] values = gamedice.getDiceValues();
		for (int i = 0; i < values.length; i++) {
			System.out.print(values[i]);
		}
		System.out.println();
		
	}

	private int checkScore() {
		return -1;
	}
	
}

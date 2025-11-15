import java.util.Scanner;

public class RockPaperScissors {
	public static final int ROCK = 1;
	public static final int PAPER = 2;
	public static final int SCISSORS = 3;

	/*
	 * A program to allow a human player to play rock - paper - scissors against the
	 * computer. If args.length != 0 then we assume the first element of args can be
	 * converted to an int
	 */
	public static void main(String[] args) {
		// CS312 Students. Do not change the following line.
		RandomPlayer computerPlayer = buildRandomPlayer(args);

		// CS312 students do no change the following line.
		// Do not create any other Scanners.
		Scanner keyboard = new Scanner(System.in);
		String name = getName(keyboard);
		int numRounds = getRounds(keyboard, name);
		playGame(keyboard, name, numRounds, computerPlayer);
		keyboard.close();
	}

	/*
	 * Build the random player. If args is length 0 then the default RandomPlayer is
	 * built that follows a predictable sequence. If args.length > 0 then we assume
	 * we can convert the first element to an int and build the RandomPlayer with
	 * that initial value.
	 */
	public static RandomPlayer buildRandomPlayer(String[] args) {
		if (args.length == 0) {
			return new RandomPlayer();
		} else {
			int seed = Integer.parseInt(args[0]);
			return new RandomPlayer(seed);
		}
	}

	/*
	 * A method to retrieve the user's name using the scanner object created in
	 * main. The name is stored into a variable for later use.
	 */
	public static String getName(Scanner keyboard) {
		System.out.println("Welcome to ROCK PAPER SCISSORS. I, Computer, will be your opponent.");
		System.out.print("Please type in your name and press return: ");
		String name = keyboard.nextLine();
		System.out.println();
		return name;
	}

	/*
	 * A method to retrieve the number of rounds the user would like to play. The
	 * scanner keyboard is used to get the number of rounds, and the player name from before is
	 * being used to address the user.
	 */
	public static int getRounds(Scanner keyboard, String name) {
		System.out.println("Welcome " + name + ".");
		System.out.println();
		System.out.println("All right " + name + "." + " How many rounds would you like to play?");
		System.out.print("Enter the number of rounds you want to play and press return: ");
		int numRounds = keyboard.nextInt();
		return numRounds;
	}

	/*
	 * A method to play a round of ROCK, PAPER, SCISSORS. The method takes in the
	 * created scanner to read the user's input, takes in the user's name, takes in the number of 
	 * rounds to play, and takes the computer's randomly generated choices. The playGame method
	 * sends local variables as parameters to other methods and receives their returned values.
	 * The method also increments the number of draws, player wins, and computer wins at the end
	 * of each iteration in the for loop.
	 */	
	public static void playGame(Scanner keyboard, String name, int numRounds, 
			RandomPlayer computerPlayer) {
		int numDraws = 0;
		int numPlayerWins = 0;
		int numCompWins = 0;
		// Repeats the round for the desired amount of games.
		for (int round = 1; round <= numRounds; round++) { 
			System.out.println();
			System.out.println("Round " + round + ".");
			System.out.println(name + ", please enter your choice for this round.");
			System.out.print("1 for ROCK, 2 for PAPER, and 3 for SCISSORS: ");
			int userChoice = keyboard.nextInt();
			int eChoice = computerPlayer.getComputerChoice();
			// Stores the converted strings into variables in order to print them.
			String sUser = convertChoice(userChoice); 
			String sComp = convertChoice(eChoice);
			System.out.println("Computer picked " + sComp + ", " + name + " picked " + sUser + ".");
			// Retrieves the winner for the round and stores it inside a variable.
			int currentResult = roundWinner(userChoice, eChoice);
			// Increments computer wins, player wins, or draws based on the result of the game.
			if (currentResult == 4) {
				printWinner(eChoice, userChoice, currentResult);
				numCompWins++;
			} else if (currentResult == 5) {
				printWinner(userChoice, eChoice, currentResult);
				numPlayerWins++;
			} else {
				printWinner(userChoice, eChoice, currentResult);
				numDraws++;
			}
		}
		// Prints the final results of the ROCK, PAPER, SCISSORS rounds.
		finalResults(name, numRounds, numDraws, numPlayerWins, numCompWins);
	}

	/*
	 * A method to translate the integer values of the user's choice and computer's
	 * choice into string values in order to print them to the system. The method is called twice:
	 * once for the user's choice to be sent in as a parameter, and then again to translate the
	 * computer's choice. 
	 */
	public static String convertChoice(int choice) {
		if (choice == ROCK) {
			return "ROCK";
		} else if (choice == PAPER) {
			return "PAPER";
		} else if (choice == SCISSORS) {
			return "SCISSORS";
		}
		return "ERROR";
	}

	/*
	 * A method to return either a computer win, user win, or draw. The user's choice is passed
	 * into the method as well as the computer's choice for the round. The method returns 
	 * integer values back into the for loop.
	 */	
	public static int roundWinner(int userChoice, int eChoice) {
		// Winning conditions for the computer.
		if (userChoice == ROCK && eChoice == PAPER || userChoice == PAPER && eChoice == SCISSORS
				|| userChoice == SCISSORS && eChoice == ROCK) {
			return 4;
			// Winning conditions for the player.
		} else if (eChoice == ROCK && userChoice == PAPER || eChoice == PAPER && userChoice 
				== SCISSORS || eChoice == SCISSORS && userChoice == ROCK) {
			return 5;
			// Returns a draw
		} else {
			return 6;
		}
	}

	/*
	 * A method to print out the lines for winning. The winner's choice is sent to
	 * the method, the loser's choice is sent to the method, and the current result
	 * of the round is sent in to print out who won.
	 */
	public static void printWinner(int winningChoice, int losingChoice, int currentResult) {
		System.out.println();
		// Conditional for a draw.
		if (winningChoice == losingChoice) {
			System.out.println("We picked the same thing! This round is a draw.");
			// Conditional that executes which line to print based on the winning choice.
		} else if (winningChoice == ROCK) {
			System.out.print("ROCK breaks SCISSORS. ");
		} else if (winningChoice == PAPER) {
			System.out.print("PAPER covers ROCK. ");
		} else if (winningChoice == SCISSORS) {
			System.out.print("SCISSORS cut PAPER. ");
		}
		// Prints out which person won depending on the returned integer from roundWinner();
		if (currentResult == 4) {
			System.out.println("I win.");
		} else if (currentResult == 5) {
			System.out.println("You win.");
		}
	}
	
	/*
	 * The final method that determines the results of the game. The user's name is
	 * passed into the method, the number of rounds they chose, the  potential incremented number
	 *  of draws, player wins, and computer wins.
	 */
	public static void finalResults(String name, int numRounds, int numDraws, int numPlayerWins, 
			int numCompWins) {
		System.out.println();
		System.out.println();
		System.out.println("Number of games of ROCK PAPER SCISSORS: " + numRounds);
		System.out.println("Number of times Computer won: " + numCompWins);
		System.out.println("Number of times " + name + " won: " + numPlayerWins);
		System.out.println("Number of draws: " + numDraws);
		// Prints if user beat computer.
		if (numPlayerWins > numCompWins) {
			System.out.println("You, " + name + ", are a master at ROCK, PAPER, SCISSORS.");
			// Prints if computer beat user.
		} else if (numCompWins > numPlayerWins) {
			System.out.println("I, Computer, am a master at ROCK, PAPER, SCISSORS.");
			// Prints if nobody won.
		} else {
			System.out.println("We are evenly matched.");
		}
	}
}

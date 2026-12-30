/*
 * Project name: Salamatron's Star Collector
 * purpose: User must collect 3 stars to win by typing left right up or down
 * Creator : Michael Salama
 * Created for: Mr. DiAntonio
 * Class: ICS 3U1
 * Start date: Jan 11 2023
 * End date: Jan 18 2023
 * 
 * Global Vairbales -
 * endGame - boolean variable
 * lowestScore - int Variable
 * moveCounter - int variable
 * 
 * 
 */



public class Main {

	public static void main(String[] args) {
		System.out.println("Welcome to Salamatron's Star collection game\nThe goal of this game is to collect 3 stars in the lowest possible moves\nGood luck and have fun");// welcome messgae
		boolean endGame = false;// boolean for keeping the game running 
		int lowestScore=999999999;// initializing lowestScore (set to 999999999 so it deletes it and replaces it with new lowest score)
		do{
		int moveCounter = 0; // sets move counter of new game to 0
		Board board = new Board();// creates instance of board class
		board.board(); //creates board
		board.starGen(); //creates star
		board.setPlayer(); //creates player
		board.displayArray(); //displays Grid
		do{
			board.userTurn(); // calls method that allows user to move 
			board.checkStar(); // checks is user is on a star
			board.displayArray(); // displays Grid after player moves
			moveCounter++;

		}while(board.starCount()<3); // if player collects 3 stars he wins
		System.out.println("You took "+ moveCounter+ " moves");// displays amount of moves user took
		if (moveCounter<lowestScore)// if the number of moves in previous game is less than the lowest score
		lowestScore = moveCounter;// set number of moves to lowest score
		System.out.println("Your lowest score is "+lowestScore+" moves"); // prints lowest score
		if(Utils.obtainYesNo("would you like to play again  Y/N") == 'N')// askes user if he wants to play again
		endGame = true;
		System.out.println("");
	}while(!endGame); // if user wishes to quit program
System.out.println("Thank you for playing Salamatron's star collector game");// goodbye message
}
}
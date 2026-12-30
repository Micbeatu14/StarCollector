import java.util.Scanner;
/*
 * Class name: Board
 * purpose: User must collect 3 stars to win by typing left right up or down
 * Creator : Michael Salama
 * Created for: Mr. DiAntonio
 * Class: ICS 3U1
 * Start date: Jan 11 2023
 * End date: Jan 18 2023
 * 
 * Global Vairbales -
 * star - int value
 * board - 2-D string array of size 10 by 10
 * 
 * 
 */
public class Board {
    private String [][] board = new String [10][10];// creates a 10 by 10 2D String array
    private int star; // int variable used to hold the number of stars



    public void board(){
        initalizeBoard(board);// calls initalizes board method
    }
public void initalizeBoard(String [][]board){// initalizes the board and sets all values of string 2-D array to " "
    for(int i = 0; i<board.length;i++){
        for(int j = 0; j<board[i].length;j++){
          board[i][j] = " ";
        
        }
    }
}
/*
 * method name: starGen
 * randomly generates a astrix on 1 position in the 2 d array
 * 
 * local variables-
 * x- random int value between 0 and 9
 * y- random int value between 0 and 9
 */
public void starGen(){
int x = Utils.randomBetween(0, 9);
int y = Utils.randomBetween(0, 9);
board [x][y] = "*";
}
/*
 * method name: checkStar
 * Checks if star has been collected, if so prints number of stars collected this run
 * 
 * local variables-
 *
 * 
 * return - Star
 */
public int checkStar(){

if(!isThere("*")){// calls isThere method
    star++;// if false adds 1 to number of stars
    System.out.print("you collected "+star+" Stars");//print statement
    starGen();// calls starGen method
    
}
return star;
}

/*
 * Setter - setPlayer
 * return - "U" at position 5 5  on 2-d array
 */
public String setPlayer(){
    return board[5][5] = "U";
}
/*
 * method name: getLocation
 * finds location of string value entered in the parameter
 * 
 * local variables-
 * x = int value used to find the row
 * y = int value used to find the column
 * totalSum - int variable that multiplies x by 10 to put it in the 10's place and y in the 1's place
 * 
 * return - totalSum
 */
public int getLocation(String thing){
    int x=0;
    int y=0;
    if(isThere(thing)){
        for(int i = 0; i<board.length;i++){
            for(int j = 0; j<board[i].length;j++){
            if(board[i][j].contentEquals(thing) ){
            x = i;
            y = j;
    
    }
    }
    }
}
int total =x*10+y;
return (total);
}

/*
 * method name: userTurn
 * this method deletes players original location and sets new player location
 * 
 * local variables-
 * playerLocation - int value of players original location
 * newLocation - players new location after he chooses where to move
 * row - int value of players new and old loaction
 * col - int value of players new and old loaction
 *
 * 
 */
public void userTurn(){
int playerLocation;
int newLocation;
playerLocation = getLocation("U")  ;// get original location player
newLocation = playerOptions();// gets new location of player
int row = playerLocation/10;
int col = playerLocation%10;
board[row][col] = null;// removes original player location
board[row][col] = " ";// sets it to blank
row = newLocation/10;
col = newLocation%10;
board[row][col] = "U"; // sets new player location after move
}


/*
 * method name: playerOption
 * this method gets new location of the player after user chooses where to move
 * 
 * local variables-
 * playerLocation - int value of players original location
 * validInput - boolean variable to check if user entered a valid option
 *
 * 
 * return - playerLocation 
 */
public int playerOptions(){
Scanner userInput = new Scanner(System.in); 
int playerLocation;
boolean validInput = false; // false until user enters a valid input
playerLocation = getLocation("U"); // gets current location of player
do{
System.out.println("");
System.out.println("Type Left, Right, Up or Down to move in that direction ");
String userChoice = userInput.nextLine();
if (userChoice.toLowerCase().contentEquals("left")){ // if user goes left
    if(playerLocation % 10 == 0)
        System.out.println("Invalid move, you must stay within the grid"); // checks if he leaves grid
    else{
        playerLocation = playerLocation - 1; // moves left
        validInput = true;
    }
}
else if (userChoice.toLowerCase().contentEquals("right")){ // if user goes right
    if(playerLocation % 10 == 9)
        System.out.println("Invalid move, you must stay within the grid"); // checks if he leaves grid
    else{
        playerLocation = playerLocation + 1;// moves right
        validInput = true;
    }
}
else if (userChoice.toLowerCase().contentEquals("up")){ // if user goes up
    if(playerLocation / 10 == 0)
        System.out.println("Invalid move, you must stay within the grid"); // checks if he leaves grid
    else{
        playerLocation = playerLocation - 10;  // moves up
        validInput = true;
    }
}
else if (userChoice.toLowerCase().contentEquals("down")){ // is user goes down
    if(playerLocation / 10 == 9)
        System.out.println("Invalid move, you must stay within the grid"); // checks if he leaves grid
    else{
        playerLocation = playerLocation + 10;  // moves down
        validInput = true;
    }
}
else
    System.out.print("Invalid Option entered");  // if user enters invalid option prints error message

}while(!validInput);

return playerLocation; // returns new location
}

/*
 * getter - starCount
 * 
 * returns number of stars
 * 
 */
public int starCount(){
    return star; // returns number of stars
}


/*
 * method name: display array
 * this method displays 2-d array in a nice way
 * created by - DiAntonio
 * 
 */
public void displayArray(){
    System.out.println("\n"+returnDashes(board[0].length * 4-9)); // calls return dashes method
			
    for (int i=0; i<board.length; i++) {//loop for rows
        for (int j=0; j<board[0].length ; j++)  {//loop for col
            System.out.print("|");
            System.out.print(board[i][j]);// prints row and col with | in between
            System.out.print("|");
        } 
        System.out.println("\n"+returnDashes(board[0].length * 4-9));// calls return dashes method
}
    
}
/*
 * method name: returnDashes
 * this method prints "-" equal to parameter specified amount
 * local variables-
 * temp - string variable
 *
 * 
 * return - temp
 */
public  String returnDashes(int count) {//prints dashes equal to user specified value
    String temp = "";
    for (int i=0; i<count;i++)
        temp+="-";
    return temp; 
}
/*
 * method name: isThere
 * this method checks if there value in the parameter is on the 2-d array
 * 
 * local variables-
 * there - boolean variable
 *
 * 
 * return - there 
 */
public boolean isThere(String thing){
    boolean there = false;// assumes its not on the 2-d array
    for(int i = 0; i<board.length;i++){
        for(int j = 0; j<board[i].length;j++){// looping through the array
        if(board[i][j].contentEquals(thing) ){// if value is in array
            there = true;//sets there to true
}
        }
    }
    return there;
}


}
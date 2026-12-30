	import java.util.Scanner;
	import java.util.Random;
	public class Utils {
		
/*
	 * Method Name: obtainYesNo
	 * This method will force the user to input the user to enter y or n  
	 * 
	 * Local Variables:
	 * 
	 * validInput - boolean variable used for error checking
	 * choice - user enter string variable used to compare with the valid options
	 * 
	 * return - choice.charAt(0)
	 */   
	public static char obtainYesNo(String message) {
		Scanner userInput = new Scanner(System.in);
		boolean validInput = false;
		String choice;
		
		do {
			System.out.print(message);
			choice = userInput.nextLine().toUpperCase();
			
			if(choice.equalsIgnoreCase("Y")||choice.equalsIgnoreCase("N"))
				validInput = true;
			else 
				System.out.println("You must enter y or n ONLY! Try again");
		}while(!validInput);
		return choice.charAt(0);
		
	}
	
	


		public static float inputFloat(String message) {
			Scanner userInput = new Scanner(System.in); 
			
			String result; //String variable result
			float temp =0; //Float variable temp set to 0
			boolean invalidInput =true; //Boolean variable invalidInput set to true
			while(invalidInput) {
				result = userInput.nextLine(); //Prompts user for a float value
				if(isFloat(result)) { //Checks if the inputed string is a float 
					invalidInput = false; 
					temp = Float.parseFloat(result); //Extracts the float values from the string 
													//and stores them in the variable temp
				}
				else
					System.out.println("Please enter a valid decimal number!"); //Error Message
			}
			return temp; //Returns the variable holding the inputed float value
		}
		
		//Overridden inputFloat
		public static double inputDouble(String message)	{
		
			Scanner userInput = new Scanner(System.in);
			String result;
			double temp = 0;
			boolean invalidInput = true;
			while(invalidInput) {
				result = userInput.nextLine();
				
				if(isFloat(result)) {
					invalidInput = false;
					temp = Double.parseDouble(result);
				}
				
				else
					System.out.println("Please enter a valid decimal number"); //Error Message
				
			}
			return temp;
			
		}
		
		public static int inputIntegerbetween (String message, int lowBound, int highBound) {
			boolean invalidInput = true;
			int result = 0;
			while(invalidInput) { //While loop that makes sure the user inputs a value between the high and low bounds
				result = inputInteger(message); //Stores the integer that the user entered
				if(result < lowBound) {
					System.out.println("Please enter a value larger than or equal to "+lowBound);//Error Message
				}
				else if(result > highBound) {
					System.out.println("Please enter a value smaller than or equalt to "+highBound);//Error Message
				}
				else {
					invalidInput= false;//Loop ends user was good
				}
				
			}
			return result;//Returns the int variable result containing the inputed int
			
		}
		
		public static int inputIntegerLow(String message,int lowBound) {
			
			boolean invalidInput = true;
			int result = 0;
			while(invalidInput) { //While loop that makes sure the user inputs a value above the low bound
				result = inputInteger(message); //Stores the integer that the user entered
				if(result < lowBound) {
					System.out.println("Please enter a value larger than or equal to "+lowBound);//Error Message
				}
				else {
					invalidInput= false;//Loop ends user was good
				
				}
			}
			
			return result;//Returns the int variable result containing the inputed int 
		}
		
		//Overridden inputFloat
		public static int inputInteger(String message) {
			
			Scanner userInput = new Scanner(System.in);
			String result;
			int temp = 0;
			System.out.println(message);
			while(true) {
				result = userInput.nextLine();
				
				if(isInteger(result)) {
					temp = Integer.parseInt(result);
					break;
				}
				else 
					System.out.println("please enter a valid integer");
			
			}
			return temp;
		}
		
		public static boolean isDouble(String inputtedString)	{
			try {   //Checks the string for double values
				Double.parseDouble(inputtedString); //Extracts the double value validating 
												   //that what is inputed is a double value
				return true;
			}
			catch (NumberFormatException e) { //Catching the value that is not double 
											 //and sending out an error
				return false;
			}
			
		}
		
		//Overridden isDouble
		public static boolean isInteger(String value)	{
			try {
				Integer.parseInt(value);
				return true;
			}
			catch (NumberFormatException e) {
				return false;
			}
			
		}
		
		//Overridden isDouble
		public static boolean isFloat(String value)	{
			try {
				Float.parseFloat(value);
				return true;
			}
			catch (NumberFormatException e) {
				return false;
			}
			
		}
		
		
		public static double roundDouble(double value, int decimalPlaces) {
			if(decimalPlaces <0) 
				throw new IllegalArgumentException(); //Error because the int parameter was less than zero
			return Math.round(value * Math.pow(10,  decimalPlaces))/ Math.pow(10, decimalPlaces);
							//Rounds to nearest specified decimal places
		}
		
		public static int randomBetween(int lowBound, int highBound) { 
			Random rand = new Random(); //selects random int from parameters
			int temp; //temporary integer temp int holds integers
			 if (lowBound>highBound) { //checks if lowbound is greater than highbound
				 temp = lowBound; //temp is equal to the lowbound
				 lowBound = highBound; //Makes the highbound the lowboud if the lowbound is greater than highbound
				 highBound = temp; //sets the highbound to temp
		
			 }
				return (rand.nextInt(highBound - lowBound + 1)+lowBound); //returns a random negative int
		}
		
		
	}



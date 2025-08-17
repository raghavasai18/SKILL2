package skill2;

import java.util.Scanner;

public class CharDel {
	 public static void main(String[] args) {
	        char[] charArray = {'H', 'e', 'l', 'l', 'o'};
	        String stringObject = "Welcome";
	        
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a string: ");
	        String userInput = sc.nextLine();
	        
	        System.out.println("Character Array: " + new String(charArray));
	        System.out.println("String Object: " + stringObject);
	        System.out.println("User Input String: " + userInput);
	        
	        String convertedString = new String(charArray);
	        System.out.println("Converted String from char array: " + convertedString);
	        
	        sc.close();
	 }

}

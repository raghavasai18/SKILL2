package skill2;

import java.util.Scanner;

public class StringBuilder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Get first string
        System.out.print("Enter first string: ");
        StringBuilder sb1 = new StringBuilder();

        // Get second string
        System.out.print("Enter second string: ");
        StringBuilder sb2 = new StringBuilder();

        // Show the original strings
        System.out.println("First String: " + sb1);
        System.out.println("Second String: " + sb2);

        // Append first string to second
        sb2.append(sb1.toString());


        // Show results
        System.out.println("After joining first to second:");
        System.out.println("First String (same as before): " + sb1);
        System.out.println("Second String (changed): " + sb2);

        sc.close();
    }

	private void append(String string) {
		// TODO Auto-generated method stub
		
	}
}

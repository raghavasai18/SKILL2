package skill2;

import java.util.Scanner;

public class StringBuffer {
    
    	  public static void main(String[] args) {
    		    Scanner scanner=new Scanner(System.in);
    		     System.out.print("Enter first string: ");
    		          StringBuilder sb1 = new StringBuffer(scanner.nextLine());

    		          System.out.print("Enter second string: ");
    		          StringBuffer sb2 = new StringBuffer(scanner.nextLine());
    		          System.out.println("First StringBuilder: " + sb1);
    		          System.out.println("Second StringBuilder: " + sb2);
    		          sb2.append(sb1);
    		          System.out.println("After appending :");
    		          System.out.println("First StringBuilder: " + sb1); 
    		          System.out.println("Second StringBuilder: " + sb2);
    		scanner.close();
    		}
    		}


/**
 * Hildebrandt Java CS30S/40S
 * It runs ArrayClass which does various array
 * manipulations
 * Uses a switch structure
 * Do NOT change any code in this class.
 * This class is only for testing purposes.
 */

import java.io.*;
import java.util.*;

public class DoArrayStuff
{
    public static void main(String[] args) throws IOException
    {
        ArrayClass x = new ArrayClass();
        doStuff(x);
    }    
     
    public static void doStuff(ArrayClass ac) throws IOException
    //uses a switch structure to run through all
    // the options
    {
        int choice = input();
        int num, index;
        while (choice != 11)
        {
          switch (choice)
          {
            case 1: ac.output();
                    break;
            case 2: int sum = ac.alternatingSum();
                    System.out.println("The alternating Sum is " + sum);
                    break;
            case 3: ac.reverseArray();
                    break;
            case 4: System.out.println("What item would you like to remove?");
                    num = inputNum();
                    ac.remove(num);
                    break;
            case 5: System.out.println("What item would you like to add?");
                    num = inputNum(); 
                    ac.add(num);
                    break;           
            case 6: System.out.println("What number would you like to add to the front?");
                    num = inputNum(); 
                    ac.addFront(num);
                    break;
            case 7: ac.sort();
                    break;
            case 8: num = inputNum();
                    index = ac.bsearch(num);
                    if (index == -1)
                        System.out.println(num + " is not in the list.");
                    else
                        System.out.println(num + " can be found in spot " + index);
                    break;        
            case 9: if (ac.isFull())
                        System.out.println("The array is full");
                     else
                        System.out.println("The array is not full.");
                     break;
            case 10: System.out.println("What number would you like to add to the correct spot?");
                     num = inputNum(); 
                     ac.addCorrect(num);
                     break;
                 
            default: break;
          } // switch   
          choice = input();
         }//while 
         System.out.println("You have quit the program");
    }

    public static int input() throws IOException
    // inputs a number from the menu
    {
        int num=0;
        Scanner input = new Scanner(System.in);
        
        while (num < 1 || num > 11)
        {
         System.out.println("\tMenu\n");
         System.out.println("(1) Print the list");
         System.out.println("(2) Output the alternating sum");
         System.out.println("(3) Reverse the array");
         System.out.println("(4) Remove a number");
         System.out.println("(5) Add a number to the end");
         System.out.println("(6) Add a number to the front");
         System.out.println("(7) Sort the array");
         System.out.println("(8) Search for a number");
         System.out.println("(9) Is the array full?");
         System.out.println("(10) addCorrect");
         System.out.println("(11) Quit");
         num = input.nextInt();
         
        } 
        return num;
    } // input  
    
    private static int inputNum() throws IOException
    // inputs a name to search for
    {
        
        int number;
        System.out.println("Enter a number:\n");
        Scanner input = new Scanner(System.in);
        number = input.nextInt();
        return number;
    }  
}  //end of DoArrayStuff
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package stringmanipulate;

import java.util.Scanner;


public class StringManipulate 
{

    public static boolean isPalindrome(String input)
    {
        for(int i =0; i<input.length(); i++)
            {
                if(input.charAt(i) != input.charAt(input.length()-1-i))
                {
                    return false;
                }
            }
        return true;
    }
    
    public static int countVowels(String input)
    {
        char[] vowels = {'a', 'e','i','o','u'};
        int counter =0;
        for(int i=0; i<input.length(); i++)
        {
            for(int j =0; j<vowels.length;j++)
            {
                if(input.charAt(i) == vowels[j])
                {
                    counter++;
                }
            }
        }
        return counter;
    }

    public static int countWords(String input)
    {
        int counter = 1;
        for(int i =0; i<input.length(); i++)
        {
            if(input.charAt(i) == ' ')
            {
                counter++;
            }
        }
        return counter;
    }
    public static void main(String[] args) 
    {
        int option = 0;
        boolean choice = true;
         //declaring scanner
        Scanner keyboard = new Scanner(System.in);
        
        //will run until the user asks to quit the program
        while(choice)
        {
            //printing out the number
            System.out.println("1.Check if a string is a palindrome \n 2.Count the number of vowels in a string \n 3.Count the number of words in a sentence \n 4.Exit the program");
            System.out.print(":");
            
            //checking if the input is a number
            if(keyboard.hasNextInt())
            {
                option = keyboard.nextInt();
            }
            else
            {
                option = 0;
                System.out.println("Not vaild option!");
            }
            
            //
            switch(option)
            {
                //
                case 1:
                    System.out.print("please enter a word no spaces: ");
                    boolean result = isPalindrome((keyboard.next()).toLowerCase());
                    if(result)
                    {
                        System.out.println("\nIt is a palindrome");
                    }
                    else
                    {
                        System.out.println("\nIt is not a palindrome");
                    }
                    break;
                
                //
                case 2:
                    System.out.print("please enter a word or sentance: ");
                    System.out.println("\nThere are "+countVowels((keyboard.next() + keyboard.nextLine()).toLowerCase())+" vowels.");
                    
                    break;
                    
                //
                case 3:
                    System.out.print("please enter a sentance: ");
                    System.out.println("the number of words are " + countWords((keyboard.next() + keyboard.nextLine()).toLowerCase()));
                    
                    break;
                    
                //
                case 4:
                    choice = false;
                    break;
                    
                //if the option choosen is not 1-4
                default:
                    System.out.println("invalde choose");
            }
            
            System.out.print("\n\n\n\n\n\n");
        }
        
        keyboard.close();
        
    }
    
}


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.numberfinder;
import java.util.Scanner;
/**
 *
 * @author 17248
 */
public class Numberfinder 
{
    //checking if the number inputted is prime returning a bool
    public static boolean isPrime(int num)
    {
        if(num == 1)
        {
            return false;
        }
        else if(num == 2|| num==3)
        {
            return true;
        }
        for(int i=2; i<num; i++)
        {
            if(num%i==0)
            {
                return false;
            }
        }
        return true;
    }
    //returning the factorial of the number inputed
    public static int factorial(int num)
    {
        int output =1;
        for(int i=1; i<=num; i++)
        {
            output *= i;
        }
        return output;
    }
    //checking if the number is true returning a bool
    public static boolean isEven(int num)
    {
        if(num%2 == 0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    //prints out the multiplication table of the number input
    public static void printTable(int num)
    {
        for(int i =1;i<=10;i++)
        {
            System.out.println(num + "X" + i + "=" + num*i + " ");
        }
    }

    public static void main(String[] args) 
    {
        //declaring variables
        boolean choice = true ;
        int option = 0;

        //declaring scanner
        Scanner keyboard = new Scanner(System.in);
        
        //will run until the user asks to quit the program
        while(choice)
        {
            //printing out the number
            System.out.println("Choose a number out\n 1.Check if a number is Prime or Not.\n 2.Find the Factorial of a number.\n 3.Check if a number is Even\n 4.Generate a multiplication table for a given number. - multiplication of the number by 1 through 10\n 5.quit program");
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
            
            //a switch with diffrent cases for the options in the menu
            switch(option)
            {
                //prompts the user for a number and says if the number is prime or not
                case 1:
                    System.out.print("Pick a number:");

                    if(isPrime(keyboard.nextInt()))
                    {
                        System.out.println("The number is prime!!");
                    }
                    else
                    {
                        System.out.println("The number is either not prime or 1!!");
                    }
                    break;
                
                //prompts the user for a number and prints out the factorial of that number
                case 2:
                    System.out.print("Pick a number:");
                    
                    System.out.println("Your answer is: " + factorial(keyboard.nextInt()));
                    
                    break;
                    
                //prompts the user for a number and says if the number is even or not
                case 3:
                    System.out.print("Pick a number:");

                    if(isEven(keyboard.nextInt()))
                    {
                        System.out.println("Is even!");
                    }
                    else
                    {
                        System.out.println("Is not even!");
                    }
                    
                    break;
                    
                //will run the printTable function with input from the user
                case 4:
                    System.out.print("Pick a number:");
                    
                    printTable(keyboard.nextInt());
                    
                    break;
                    
                //will close the while loop
                case 5:
                    choice = false;
                    
                    break;
                    
                //if the option choosen is not 1-5
                default:
                    System.out.println("invalde choose");
            }
            
            System.out.print("\n\n\n\n\n\n");
        }
        
        keyboard.close();
    }
    
}

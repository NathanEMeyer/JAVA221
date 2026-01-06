/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package midterm1;

import java.util.Scanner;
/**
 *
 * @author 17248
 */
public class Midterm1 
{

    public static void main(String[] args) 
    {
       //declurations
       int[] array = {0};
       int size =1;
       int choice =0;
       boolean done = false;
       Scanner keyboard = new Scanner(System.in);
       
       //to make it look nicer i have done as false until it becomes true that the user is done
       while(!done)
       {
           System.out.println("Choose a number out\n 1.Create an Empty array \n 2.Fill array\n 3.Sum\n 4.Max\n 5.Average\n6.Find an element in the array \n7.Print all elements of the array\n8.Quit the program");
           System.out.print(":");
           
           if(keyboard.hasNextInt())
            {
                choice = keyboard.nextInt();
            }
            else
            {
                choice = 0;
                System.out.println("Not vaild option!");
            }
           
           switch(choice)
           {
               
               case 1:
                   System.out.println("how big do you want your array to be");
                   size = keyboard.nextInt();
                   array = CreateEmptyArray(size);
                   break;
                   
               case 2:
                   FillArray(array);
                   break;
                
               case 3:
                   System.out.println("The sum of the array is "+ Sum(array));
                   break;
                
               case 4:
                   System.out.println("The biggest integer in the array is "+ Max(array));
                   break;
                   
               case 5:
                   System.out.println("The average of the array is "+ Average(array));
                   break;
                   
               case 6:
                   System.out.println("What integer are you looking for? ");
                   size = keyboard.nextInt();
                   
                   if(Find(array,size) != -1)
                   {
                       System.out.println("Your integer was at " + Find(array,size));
                   }
                   else
                   {
                       System.out.println("Your integer is not in the array");
                   }
                   
                   break;
                   
               case 7:
                   display(array);
                   break;
                
               case 8:
                   done = true;
                   break;
               default:
                  System.out.println("not one of the choices");
                  
           }
           System.out.println("\n");
       }
       
       keyboard.close();
    }
    
    //creates empty array and fills it with 0
     public static int[] CreateEmptyArray (int size)
     {
         int[] array = new int[size];
         
         for(int i=0; i<array.length; i++)
         {
             array[i] = 0;
         }
         
         return array;
     }
     
     //prompts the user per entry
     public static void FillArray (int [] a)
     {
        Scanner keyboard = new Scanner(System.in);
         for(int i=0; i<a.length; i++)
         {
             System.out.print("please put in a number for the " + i+1 +" spot: ");
             a[i] = keyboard.nextInt();
         }
         
     }
     
     //adds all of the values together
     public static int Sum(int[] a)
     {
         int sum =0;
         for(int i:a)
         {
             sum += i;
         }
         
         return sum;
     }
     
     //finds the biggest value
     public static int Max(int[] a)
     {
         int max =0;
         
         for(int i:a)
         {
             if(i>max)
             {
                 max =i;
             }
         }
         
         return max;
     }
     
     //uses the sum func and type casting the length of the array to double
     public static double Average (int [] a)
     {
         return Sum(a)/((double)a.length);
     }
     
     //looks for the integer the user put in. returns -1 if not there
     public static int Find (int [] a, int val)
     { 
         for(int i=0; i<a.length; i++)
         {
             if(val == a[i])
             {
                 return i;
             }
         }
         return -1;
     }
     
     //prints the array
     public static void display (int [] a)
     {
        for(int i:a)
        {
            System.out.print("   " + i);
        }
        System.out.println();
     }
}

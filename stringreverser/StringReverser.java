/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package stringreverser;

import java.util.Scanner;


public class StringReverser 
{
    
    public static String reverseString(String s)
    {
        if(s.length() == 1)
        {
            return s;
        }
        else
        {
            return reverseString(s.substring(1)) +s.charAt(0) ;
        }
    }
    
    public static void main(String[] args) 
    {
        Scanner keyboard = new Scanner(System.in);
        String s = keyboard.next();
        System.out.println(reverseString(s));
        
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package array2d;

import java.util.Random;

/**
 *
 * @author 17248
 */
public class Array2d 
{
    public static void main(String[] args) 
    {
        int[][] newArray = create2DArray(10,5,0);
        print(newArray);
        fillRandom(newArray,0,5);
        print(newArray);
        if(find(newArray,25))
        {
            System.out.println(" 25 is there");
        }
        if(find(newArray,3))
        {
            System.out.println("3 is there");
        }
        
        System.out.println(sumAll(newArray));
        
        int[][] transposeOfArray = transpose(newArray);
        print(transposeOfArray);
        
        int[] summedRows = rowSums(newArray);
        for(int val:summedRows)
        {
            System.out.print(val+" ");
        }
        System.out.println();
    }

    public static int[][] create2DArray(int rows, int cols, int initValue)
    {
        int[][] ArrNewMD = new int[rows][cols];
        for(int i=0;i<rows; i++)
        {
            for(int j=0;j<cols;j++)
            {
                ArrNewMD[i][j] = initValue;
            }
        }
        return ArrNewMD;
        
    }
    
    public static void print(int[][] a)
    {
        for(int i =0; i<a.length; i++)
        {
            for(int j =0; j<a[i].length; j++)
            {
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
    }
    
    public static void fillRandom(int[][] a, int min, int max)
    {
        Random rand = new Random();
        
        int range =(max-min)+1;
        
        for(int i =0; i<a.length; i++)
        {
            for(int j =0; j<a[i].length; j++)
            {
                a[i][j] =rand.nextInt(min, max+1);
            }
        }
        
    }
    
    public static boolean find(int[][] a, int value)
    {
        for(int i =0; i<a.length; i++)
        {
            for(int j =0; j<a[i].length; j++)
            {
                if(a[i][j]==value)
                {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static int sumAll(int[][] a)
    {
        int sum =0;
        for(int[]r:a)
        {
            for(int c:r)
            {
                sum += c;
            }
        }
        return sum;
    }
    
    public static int[] rowSums(int[][] a)
    {
        int[] rowSum = new int[a.length];
        
        for(int i =0; i<rowSum.length; i++)
        {
            rowSum[i] = 0;
        }
        
        for(int i =0; i<a.length; i++)
        {
            for(int j =0; j<a[i].length; j++)
            {
                rowSum[i] += a[i][j];
            }
        }
        return rowSum;
    }
    
    public static int[][] transpose(int[][] a)
    {
        int[][] tran = new int[a[0].length][a.length];
        
        for(int i =0; i<tran.length; i++)
        {
            for(int j =0; j<tran[i].length; j++)
            {
                tran[i][j] = a[j][i];
            }
        }
        
        return tran;
    }
}




package labasgviva2;

import java.util.Scanner;

public class Q1 {

    public static Boolean isPrime(int num)
    {
       if(num<=1)
       {
           return false;
       }
       for(int i=2; i<=(Math.sqrt(num)); i++)
       {
           if(num%i==0)
           {
               return false;
           }            
       } 
       return true;      
    }
    
    public static int getNearestPrime(int num)
    {
        if(isPrime(num))
        {
            return num;
        }
        
        for(int i=1; ; i++)
        {
            int l = num-i;
            int h = num+i;
            
            if(l>=2)
            {
                
                if(isPrime(l))
                {
                    return l;   
                }
            }
            
            if(isPrime(h))
            {
                return h;
            }
        }
        
    }
    public static void main(String[] args) {
       System.out.print("Enter any integer number: ");
       Scanner s = new Scanner(System.in);
       int num = s.nextInt();
       System.out.println(getNearestPrime(num)); 
    }
}

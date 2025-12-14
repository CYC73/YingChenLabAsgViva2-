package labasgviva2;

import java.util.Scanner;

public class Q5 {

    public static int charToValue(char c) 
    {
        if (c >= '0' && c <= '9') 
        {
            return c - '0';
        } 
        else if (c >= 'A' && c <= 'Z') 
        {
            return c - 'A' + 10;
        } 
        else if (c >= 'a' && c <= 'z') 
        {
            return c - 'a' + 10;
        }
        return -1; 
    }
    
    public static char valueToChar(int value)
    {
        if (value >= 0 && value <= 9) 
        {
            return (char) (value + '0');
        } 
        else if (value >= 10 && value <= 35) 
        {
            return (char) (value - 10 + 'A'); 
        }
        return '?'; 
    }
    
    public static double convertToBaseTen(String num, int base)
    {
        boolean isNeg = num.charAt(0) == '-';
        if (isNeg) 
        {
            num = num.substring(1); 
        }       
        
        String intPart;
        String fracPart;
        int dot = num.indexOf('.');
        if (dot == -1) 
        {
            intPart = num;
            fracPart = "";
        } 
        else 
        {
            intPart = num.substring(0, dot);
            fracPart = num.substring(dot + 1);
        }
        
        int power = 0;
        double sum = 0;
        for(int i=intPart.length()-1;i>=0;i--)
        {
            char c = intPart.charAt(i);
            int digVal = charToValue(c);
            if (digVal >= base) 
            {
                System.out.println("Invalid digit '" + c + "' for the current base " + base + ".");  
                break;
            }
            double parSum = Math.pow(base , power) * digVal;
            sum += parSum;
            power++;
        }
        
        int powerFrac = -1; 
        for (int i = 0; i < fracPart.length(); i++) 
        {
            char c = fracPart.charAt(i);
            int digVal = charToValue(c);

            if (digVal >= base) 
            {
                 System.out.println("Invalid fractional digit '" + c + "' for the current base " + base + ".");
                 break;
            }

            double parSumFrac = digVal * Math.pow(base, powerFrac);
            sum += parSumFrac;
            powerFrac--;
        }
        
        if (isNeg) 
        {
            return -sum;
        } 
        else 
        {
            return sum;
        }
    }
    
    public static String convertFromBaseTen(double num, int base)
    {
        boolean isNeg = num < 0;
        num = Math.abs(num);
//* long
        int intPart = (int) num;
        double fracPart = num - intPart;
        
        String intRes = "";
        if (intPart == 0) 
        {
            intRes = "0";
        } 
        else 
        {
            int value = intPart;
            while (value > 0) 
            {
                int remainder = (value % base);
                intRes = valueToChar(remainder) + intRes; 
                value /= base;
                
            }
        }
        
        String fracRes = "";
    
    
        if (fracPart > 0) 
        { 
            double valueFrac = fracPart;
            int maxDec = 8;

            for (int i = 0; i < maxDec; i++) 
            { 
                valueFrac *= base;
                int digit = (int) valueFrac; 
                    
                fracRes = fracRes + valueToChar(digit);

                valueFrac -= digit;

                if (valueFrac == 0.0) 
                { 
                    break;
                }
            }

            fracRes = "." + fracRes;
        }

        String result = intRes + fracRes;

        if (isNeg) 
        {
            result = "-" + result;
        }

        return result;
    }

    public static void main(String[] args) 
    {
        int base;
        int targetBase;
        String num;
        Scanner s = new Scanner(System.in);
        do
        {
            System.out.print("Enter number: ");
            num = s.next();
    
            System.out.print("From base: ");
            base = s.nextInt();
    
            System.out.print("To base: ");
            targetBase = s.nextInt();
 
            if (base < 2 || base > 36 || targetBase < 2 || targetBase > 36) 
            {
                System.out.println("Bases must be between 2 and 36.\n");
            }  
        }
        while(base < 2 || base > 36 || targetBase < 2 || targetBase > 36);
              
        double base10Val = convertToBaseTen(num, base);
        String finalRes = convertFromBaseTen(base10Val, targetBase);
        System.out.println("Result number: " + finalRes);
        
    }
}    
    

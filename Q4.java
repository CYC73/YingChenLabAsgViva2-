package labasgviva2;

import java.util.Scanner;

public class Q4 {

   
    public static double getSideBySAS(double side1, double angle, double side2) 
    {
        double angleRad = Math.toRadians(angle);
        double sideSquared = Math.pow(side1, 2) + Math.pow(side2, 2) - (2 * side1 * side2 * Math.cos(angleRad));
        return Math.sqrt(sideSquared);
    }
    
    
    public static double getAngleBySSS(double side1, double side2, double targetSide)
    {
        double numerator = Math.pow(side1, 2) + Math.pow(side2, 2) - Math.pow(targetSide, 2);
        double denominator = 2 * side1 * side2;
        double cosA = numerator / denominator;
        double angleRad = Math.acos(cosA); 
        double angleDeg = Math.toDegrees(angleRad);
        return angleDeg;            
    }
       
    public static double getArea(double a, double b, double c)
    {
        double s = (a+b+c)/2;
        double area = Math.sqrt((s*(s-a)*(s-b)*(s-c)));
        return area;
    }
    public static void main(String[] args) {
        
        Scanner s = new Scanner(System.in);
        String type;
        do
        {
            System.out.println("Enter triangle type: ");
            type = s.nextLine();
            if(type.equals("SSS"))
            {
                
                double s1, s2, s3;
                do
                {
                    System.out.print("Side 1: ");
                    s1 = s.nextDouble(); 

                    System.out.print("Side 2: ");
                    s2 = s.nextDouble(); 

                    System.out.print("Side 3: ");
                    s3 = s.nextDouble();

                    System.out.println("Triangle info");
                    System.out.printf("Side A: %.2f\n", s1);
                    System.out.printf("Side B: %.2f\n", s2);
                    System.out.printf("Side C: %.2f\n", s3);
                    if(s1+s2 <= s3 || s1+s3 <= s2 || s2+s3 <= s1)
                    {
                        System.out.println("Not a valid triangle.");
                    }
                    else
                    {
                        double angleA = getAngleBySSS(s2, s3, s1); 
                        double angleB = getAngleBySSS(s1, s3, s2); 
                        double angleC = getAngleBySSS(s1, s2, s3);
                        
                        double area = getArea(s1, s2, s3); 

                        System.out.printf("Angle BC: %.2f\n", angleA); 
                        System.out.printf("Angle AC: %.2f\n", angleB); 
                        System.out.printf("Angle AB: %.2f\n", angleC); 
                        System.out.printf("Area of Triangle: %.2f\n", area);
                    }
                    
                }while(s1+s2 <= s3 || s1+s3 <= s2 || s2+s3 <= s1);             
               
            }
            else if(type.equals("SAS"))
            {
                double s1, s2, angleA;
                System.out.print("Side 1: ");
                s1 = s.nextDouble();
                
                System.out.print("Angle (in degrees): ");
                angleA = s.nextDouble();
                
                System.out.print("Side 2: ");
                s2 = s.nextDouble();
                
                double s3 = getSideBySAS(s1, angleA, s2);
                
                System.out.println("Triangle info");
                System.out.printf("Side A: %.2f\n", s1);
                System.out.printf("Side B: %.2f\n", s2);
                System.out.printf("Side C: %.2f\n", s3);
                
                if (s1 + s2 <= s3 || s1 + s3 <= s2 || s2 + s3 <= s1) 
                {
                    System.out.println("Not a Valid Triangle.\n");
                } 
                else 
                {
                    double angleB = getAngleBySSS(s3, s2, s1); 
                    double angleC = getAngleBySSS(s3, s1, s2);
                    double area = getArea(s1, s2, s3);
                    
                    System.out.printf("Angle BC: %.2f\n", angleA); 
                    System.out.printf("Angle AC: %.2f\n", angleB); 
                    System.out.printf("Angle AB: %.2f\n", angleC); 
                    System.out.printf("Area of Triangle: %.2f\n", area);
                }
            }   
            else
            {
               System.out.println("Invalid type of triangle.");
            }
        }
        while(!type.equals("SSS") && !type.equals("SAS"));
        
        
    }
    
}

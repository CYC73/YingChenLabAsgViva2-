package labasgviva2;

import java.util.Scanner;

public class Q3 {
    
    public static double getMean(double[]numbers)
    {
        double sum = 0;
        for(int i =0; i< numbers.length; i++)
        {
            sum += numbers[i];
        }
        double mean = sum/ numbers.length;
        return mean;
    }
    
    public static int getBestRemovalIndex(double[]numbers, double targetMean)
    {
        double minDiff = Double.MAX_VALUE;
        int bestIndex = -1;
        double sum = getMean(numbers)*numbers.length;
        for(int i = 0; i<numbers.length; i++)
        {
            double testSum = sum - numbers[i];
            double testMean = testSum / (numbers.length-1);
            double testDiff = Math.abs(testMean - targetMean);
            if (minDiff > testDiff)
            {
                minDiff = testDiff;
                bestIndex = i;
            }
        }
        return bestIndex;
    }
    
    public static double getDifference(double[] numbers, double targetMean)
    {
        double diff = Math.abs(getMean(numbers) - targetMean);
        return diff;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n=0;
        int max=0;
        do
        {
            System.out.print("Enter the number of samples and maximum samples to remove: ");
            n = s.nextInt();
            max = s.nextInt();
            if(max < n)
            {
              break;
            }
            System.out.println("\nInvalid input as maximum samples to remove must be lesser than the total number of samples. ");
            
        }while(max >=n);

        System.out.print("Enter target mean: ");
        double t = s.nextDouble();
        System.out.println("Enter samples: ");
        double[] samples = new double[n];
        for(int i = 0; i< samples.length; i++)
        {
            samples[i] = s.nextDouble();
        }
        for(int removeC = 0; removeC <max; removeC++ )
        {
            int bestIndex = getBestRemovalIndex(samples, t);
            double removedVal = samples[bestIndex];
            double[] newSamples = new double[samples.length-1];
            int newIndex =0;
            for(int previousIndex = 0; previousIndex < samples.length; previousIndex++ )
            {
                if(previousIndex != bestIndex)
                {
                    newSamples[newIndex] = samples[previousIndex];
                    newIndex++;
                }
            }
            samples = newSamples;
            System.out.printf("Removed %.1f, new mean: %.2f\n", removedVal, getMean(samples));
            
        }
        System.out.printf("Final mean: %.2f\n", getMean(samples));
        System.out.printf("Difference with target mean: %.2f\n", getDifference(samples, t));
        
    }
    
}

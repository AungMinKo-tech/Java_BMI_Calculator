import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Enter your height(centimeter): ");
        double h = s.nextDouble();
        double height = h / 100;

        System.out.print("Enter your weight(pound): ");
        double w = s.nextDouble();
        double weight = w * 0.45359237;

        double bmi = (weight/(height*height));

        if(bmi < 16)
            System.out.println("Severe Thinness");

        else if(bmi >= 16 && bmi <= 17)
            System.out.println("Moderate Thinness");

        else if(bmi >= 17 && bmi <= 18.5)
            System.out.println("Mild Thinness");

        else if(bmi >= 18.5 && bmi <= 25)
            System.out.println("Normal");

        else if(bmi >= 25 && bmi <= 30)
            System.out.println("Overweight");

        else if(bmi >= 30 && bmi <= 35)
            System.out.println("Obese Class 1");

        else if(bmi >= 35 && bmi <= 40)
            System.out.println("Obese Class 2");

        else
            System.out.println("Obese Class 3");
    }
}
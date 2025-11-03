package math;

import java.util.Scanner;

public class area {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); //create the scanner of the object 

        System.out.println("Enter the Area : ");
        float radius = sc.nextFloat();

        double area = 3.142 * radius * radius;
        System.out.println("Area of the Circle : " + area);
        
        sc.close(); //closes the scanner
    }
}

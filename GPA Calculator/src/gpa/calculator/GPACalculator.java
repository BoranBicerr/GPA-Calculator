/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gpa.calculator;
import java.util.Scanner;
/**
 *
 * @author boerd
 */
public class GPACalculator {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         /*
         * Take grades and credits for courses until the grade is negative
         * Calculate the GPA
         * For n classes (Grade1*Credits1 + ... + GradeN*CreditsN) / (Credits1 + ... + CreditsN)
         */
        
        
        Scanner input= new Scanner(System.in);
        
        int totalCredits = 0;
        double sum = 0;
        
        System.out.println("Enter the first grade: ");
        double grade = input.nextDouble();
        System.out.println("Enter the first credits: ");
        int credits = input.nextInt();
        
        while (grade != -1){
            sum += grade*credits;
            totalCredits += credits;
            System.out.println("Enter the next grade (Enter -1 to stop): ");
            grade = input.nextDouble();
            
            if (grade != -1){
                System.out.println("Enter next credits: ");
                credits = input.nextInt();
            }
        }
        if(totalCredits == 0){
            System.out.println("Wrong credit value.");
        }else{
            System.out.println("GPA: " + sum/totalCredits);
        }
    }
    
}

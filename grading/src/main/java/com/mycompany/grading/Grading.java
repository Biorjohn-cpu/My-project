package com.mycompany.grading;

import java.util.Scanner;

public class Grading {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] gradeCount = new int[10]; // index 1–9 for grades
        int student = 1;

        while (student <= 5) {
            System.out.print("Enter score for student " + student + ": ");
            int score = input.nextInt();

            int grade;
            String remark;

            
            if (score >= 80 && score <= 100) {
                grade = 1; remark = "D1";
            } else if (score >= 75 && score <= 79) {
                grade = 2; remark = "D2";
            } else if (score >= 66 && score <= 74) {
                grade = 3; remark = "C3";
            } else if (score >= 60 && score <= 65) {
                grade = 4; remark = "C4";
            } else if (score >= 50 && score <= 59) {
                grade = 5; remark = "C5";
            } else if (score >= 45 && score <= 49) {
                grade = 6; remark = "C6";
            } else if (score >= 35 && score <= 44) {
                grade = 7; remark = "P7";
            } else if (score >= 30 && score <= 34) {
                grade = 8; remark = "P8";
            } else {
                grade = 9; remark = "F";
            }
            
           System.out.println("Score: " + score + " | Grade: " + grade + " | Remark: " + remark);

            gradeCount[grade]++; // count this grade
            student++;          // move to next student
        }

        // Summary
        System.out.println("\n--- Summary ---");
        for (int i = 1; i <= 9; i++) {
            System.out.println("Grade " + i + ": " + gradeCount[i] + " student(s)");
        }
    }
}    

     
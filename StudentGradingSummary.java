import java.util.Scanner;

public class StudentGradingSummary {

    // Method to get grade from score
    public static int getGrade(int score) {
        if (score >= 80 && score <= 100) {
            return 1;
        } else if (score >= 75) {
            return 2;
        } else if (score >= 66) {
            return 3;
        } else if (score >= 60) {
            return 4;
        } else if (score >= 50) {
            return 5;
        } else if (score >= 45) {
            return 6;
        } else if (score >= 35) {
            return 7;
        } else if (score >= 30) {
            return 8;
        } else {
            return 9;
        }
    }

    // Method to get remark from grade
    public static String getRemark(int grade) {
        if (grade == 1 || grade == 2) {
            return "Distinction";
        } else if (grade >= 3 && grade <= 6) {
            return "Credit";
        } else if (grade == 7 || grade == 8) {
            return "Pass";
        } else {
            return "Fail";
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] gradeCount = new int[10]; // Grades 1 to 9

        int student = 1;

        while (student <= 5) {
            System.out.print("Enter score for student " + student + ": ");
            int score = input.nextInt();

            if (score < 0 || score > 100) {
                System.out.println("Invalid score. Enter a number between 0 and 100.\n");
                continue;
            }

            int grade = getGrade(score);
            String remark = getRemark(grade);

            System.out.println("Student " + student + " - Score: " + score + ", Grade: " + grade + ", Remark: " + remark + "\n");

            gradeCount[grade]++;
            student++;
        }

        System.out.println("\n--- Grade Summary ---");
        for (int i = 1; i <= 9; i++) {
            System.out.println("Grade " + i + ": " + gradeCount[i] + " student(s)");
        }
    }
}

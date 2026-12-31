import java.util.Scanner;

public class Task2_StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();

        while (n <= 0) {
            System.out.print("Enter a valid subject count: ");
            n = sc.nextInt();
        }

        int total = 0;

        for (int i = 1; i <= n; i++) {
            int mark;

            do {
                System.out.print("Enter subject " + i + " mark: ");
                mark = sc.nextInt();

                if (mark < 0 || mark > 100) {
                    System.out.println("Marks must be 0-100.");
                }
            } while (mark < 0 || mark > 100);

            total += mark;
        }

        double average = (double) total / n;
        String grade;

        if (average >= 90) {
            grade = "A+";
        } else if (average >= 80) {
            grade = "A";
        } else if (average >= 70) {
            grade = "B";
        } else if (average >= 60) {
            grade = "C";
        } else if (average >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }

        System.out.println("\n=== STUDENT RESULT ===");
        System.out.println("Total Marks: " + total);
        System.out.printf("Average: %.2f%%%n", average);
        System.out.println("Grade: " + grade);

        sc.close();
    }
}
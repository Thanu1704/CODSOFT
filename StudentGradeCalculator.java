import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of subjects: ");
        int subjectCount = scanner.nextInt();

        if (subjectCount <= 0) {
            System.out.println("Number of subjects must be positive.");
            scanner.close();
            return;
        }

        int[] marks = new int[subjectCount];
        int totalMarks = 0;

        for (int i = 0; i < subjectCount; i++) {
            int mark;
            while (true) {
                System.out.print("Enter marks for subject " + (i + 1) + " (0-100): ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Enter a valid integer.");
                    scanner.next();
                    continue;
                }
                mark = scanner.nextInt();
                if (mark < 0 || mark > 100) {
                    System.out.println("Marks must be between 0 and 100.");
                } else {
                    break;
                }
            }
            marks[i] = mark;
            totalMarks += mark;
        }

        double averagePercentage = (double) totalMarks / subjectCount;
        char grade = calculateGrade(averagePercentage);

        System.out.println("=== RESULT ===");
        System.out.println("Total Marks: " + totalMarks + " out of " + (subjectCount * 100));
        System.out.printf("Average Percentage: %.2f%%", averagePercentage);
        System.out.println("Grade: " + grade);

        scanner.close();
    }

    private static char calculateGrade(double percentage) {
        if (percentage >= 90) {
            return 'A';
        } else if (percentage >= 80) {
            return 'B';
        } else if (percentage >= 70) {
            return 'C';
        } else if (percentage >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }
}
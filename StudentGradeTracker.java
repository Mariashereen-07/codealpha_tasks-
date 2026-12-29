import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] names = new String[5];
        int[] marks = new int[5];

        // Get student details
        for (int i = 0; i < 5; i++) {

            System.out.print("Enter student name: ");
            names[i] = sc.nextLine();

            System.out.print("Enter student mark: ");
            marks[i] = sc.nextInt();
            sc.nextLine();
        }

        // Display student details
        System.out.println("\n--- STUDENT DETAILS ---");

        for (int i = 0; i < 5; i++) {

            System.out.println("Name: " + names[i]);
            System.out.println("Mark: " + marks[i]);
        }

        // Calculate total, highest and lowest
        int total = 0;
        int highest = marks[0];
        int lowest = marks[0];

        for (int i = 0; i < 5; i++) {

            total = total + marks[i];

            if (marks[i] > highest) {
                highest = marks[i];
            }

            if (marks[i] < lowest) {
                lowest = marks[i];
            }
        }

        // Calculate average
        double average = (double) total / 5;

        // Display results
        System.out.println("\n--- RESULT ---");

        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);
        System.out.println("Highest Mark: " + highest);
        System.out.println("Lowest Mark: " + lowest);

        sc.close();
    }
}
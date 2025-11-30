import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> studentNames = new ArrayList<>();
        ArrayList<Integer> studentMarks = new ArrayList<>();

        System.out.println("=== Student Grade Tracker ===");

        while (true) {
            System.out.print("Enter Student Name (or type 'exit' to stop): ");
            String name = sc.nextLine();

            if (name.equalsIgnoreCase("exit")) {
                break;
            }

            System.out.print("Enter " + name + "'s Marks: ");
            int marks = sc.nextInt();
            sc.nextLine(); 

            studentNames.add(name);
            studentMarks.add(marks);

            System.out.println("Student Added!\n");
        }

        if (studentNames.isEmpty()) {
            System.out.println("No student data available.");
            return;
        }
        int sum = 0;
        int highest = studentMarks.get(0);
        int lowest = studentMarks.get(0);
        String highestStudent = studentNames.get(0);
        String lowestStudent = studentNames.get(0);

        for (int i = 0; i < studentMarks.size(); i++) {
            int mark = studentMarks.get(i);
            sum += mark;

            if (mark > highest) {
                highest = mark;
                highestStudent = studentNames.get(i);
            }

            if (mark < lowest) {
                lowest = mark;
                lowestStudent = studentNames.get(i);
            }
        }

        double average = sum / (double) studentMarks.size();
        System.out.println("\n=== Summary Report ===");
        System.out.println("Total Students: " + studentNames.size());
        System.out.println("Average Score: " + average);
        System.out.println("Highest Score: " + highest + " ( " + highestStudent + " )");
        System.out.println("Lowest Score: " + lowest + " ( " + lowestStudent + " )");

        System.out.println("\n=== Student List ===");
        for (int i = 0; i < studentNames.size(); i++) {
            System.out.println((i + 1) + ". " + studentNames.get(i) + " - " + studentMarks.get(i));
        }
        sc.close();
    }
}

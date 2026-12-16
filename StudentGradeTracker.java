import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int tamil;
    int english;
    int maths;

    Student(String name, int tamil, int english, int maths) {
        this.name = name;
        this.tamil = tamil;
        this.english = english;
        this.maths = maths;
    }

    int getTotal() {
        return tamil + english + maths;
    }

    double getAverage() {
        return getTotal() / 3.0;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("===== STUDENT GRADE TRACKER =====");

        while (true) {
            System.out.print("\nEnter student name: ");
            String name = input.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Name cannot be empty. Try again.");
                continue;
            }

            int tamil = readMark(input, "Tamil");
            int english = readMark(input, "English");
            int maths = readMark(input, "Maths");

            students.add(new Student(name, tamil, english, maths));

            System.out.print("\nAdd another student? (yes/no): ");
            String answer = input.nextLine().trim();

            if (!answer.equalsIgnoreCase("yes")) {
                break;
            }
        }

        System.out.println("\n========== STUDENT REPORT ==========");

        int highest = -1;
        int lowest = 301;
        String highestStudent = "";
        String lowestStudent = "";
        int grandTotal = 0;

        for (Student student : students) {
            int total = student.getTotal();
            double average = student.getAverage();

            System.out.println("\nStudent Name: " + student.name);
            System.out.println("Tamil: " + student.tamil);
            System.out.println("English: " + student.english);
            System.out.println("Maths: " + student.maths);
            System.out.println("Total: " + total + " / 300");
            System.out.printf("Average: %.2f%n", average);

            grandTotal += total;

            if (total > highest) {
                highest = total;
                highestStudent = student.name;
            }

            if (total < lowest) {
                lowest = total;
                lowestStudent = student.name;
            }
        }

        System.out.println("\n========== CLASS SUMMARY ==========");
        System.out.println("Number of students: " + students.size());
        System.out.println("Highest total: " + highest + " (" + highestStudent + ")");
        System.out.println("Lowest total: " + lowest + " (" + lowestStudent + ")");
        System.out.printf("Class average: %.2f%n",
                grandTotal / (double) students.size());

        System.out.println("\nProject completed successfully!");
        input.close();
    }

    // Accepts only whole-number marks from 0 to 100.
    static int readMark(Scanner input, String subject) {
        while (true) {
            System.out.print("Enter " + subject + " mark (0-100): ");

            if (input.hasNextInt()) {
                int mark = input.nextInt();
                input.nextLine(); // Clear the remaining newline.

                if (mark >= 0 && mark <= 100) {
                    return mark;
                }
            } else {
                input.nextLine(); // Clear invalid input.
            }

            System.out.println("Please enter a valid mark from 0 to 100.");
        }
    }
}

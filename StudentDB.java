import java.util.Scanner;
class Student {
    int regNo;
    String name;
    double physics, chemistry, maths, biology, language;
    double average;

    static int studentCount = 0;
    static Student[] allStudents = new Student[100];

    Student() {
        studentCount++;
        allStudents[studentCount - 1] = this;
    }

    void getDetails(Scanner sc) {
        System.out.print("Enter Register Number: ");
        regNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter marks in Physics, Chemistry, Maths, Biology, Language: ");
        physics = sc.nextDouble();
        chemistry = sc.nextDouble();
        maths = sc.nextDouble();
        biology = sc.nextDouble();
        language = sc.nextDouble();
    }

    double computeAverage() {
        average = (physics + chemistry + maths + biology + language) / 5.0;
        return average;
    }

    double computeAverage(double bonusMarks) {
        average = (physics + chemistry + maths + biology + language + bonusMarks) / 5.0;
        return average;
    }

    void display() {
        System.out.printf("Reg No: %d | Name: %s | Average: %.2f%n", regNo, name, average);
    }

    static void displayAverageBetween70And80() {
        System.out.println("\nStudents with average between 70 and 80:");
        boolean found = false;
        for (int i = 0; i < studentCount; i++) {
            Student s = allStudents[i];
            if (s.average >= 70 && s.average <= 80) {
                s.display();
                found = true;
            }
        }
        if (!found) System.out.println("None found.");
    }

    static int countLanguageBelow40() {
        int count = 0;
        for (int i = 0; i < studentCount; i++) {
            if (allStudents[i].language < 40) count++;
        }
        return count;
    }

    static int countAverageAbove80() {
        int count = 0;
        for (int i = 0; i < studentCount; i++) {
            if (allStudents[i].average > 80) count++;
        }
        return count;
    }
}

public class StudentDB {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) {
            students[i] = new Student();
            System.out.println("\n--- Student " + (i + 1) + " ---");
            students[i].getDetails(sc);
            students[i].computeAverage();
        }
        System.out.println("\n--- All Student Records ---");
        for (int i = 0; i < n; i++) {
            students[i].display();
        }
        Student.displayAverageBetween70And80();

        System.out.println("\nNumber of students scoring less than 40 in Language: "
                + Student.countLanguageBelow40());

        System.out.println("Number of students with average above 80: "
                + Student.countAverageAbove80());

        System.out.println("\nTotal students created (static counter): " + Student.studentCount);

        sc.close();
    }
}
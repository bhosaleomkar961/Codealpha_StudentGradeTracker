import java.util.ArrayList;
import java.util.Scanner;

class Student {

    String name;
    String enrollment;
    int maths, dsa, dbms, os, cn;

    Student(String name, String enrollment,
            int maths, int dsa, int dbms,
            int os, int cn) {

        this.name = name;
        this.enrollment = enrollment;
        this.maths = maths;
        this.dsa = dsa;
        this.dbms = dbms;
        this.os = os;
        this.cn = cn;
    }

    int getTotal() {
        return maths + dsa + dbms + os + cn;
    }

    double getAverage() {
        return getTotal() / 5.0;
    }

    int getHighest() {
        int highest = maths;

        if (dsa > highest)
            highest = dsa;

        if (dbms > highest)
            highest = dbms;

        if (os > highest)
            highest = os;

        if (cn > highest)
            highest = cn;

        return highest;
    }

    int getLowest() {
        int lowest = maths;

        if (dsa < lowest)
            lowest = dsa;

        if (dbms < lowest)
            lowest = dbms;

        if (os < lowest)
            lowest = os;

        if (cn < lowest)
            lowest = cn;

        return lowest;
    }

    String getGrade() {

        double avg = getAverage();

        if (avg >= 90)
            return "A+";
        else if (avg >= 80)
            return "A";
        else if (avg >= 70)
            return "B";
        else if (avg >= 60)
            return "C";
        else if (avg >= 40)
            return "D";
        else
            return "F";
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("      STUDENT GRADE TRACKER");
            System.out.println("================================");
            System.out.println("1. Add Student Record");
            System.out.println("2. View All Records");
            System.out.println("3. Total Students");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("\nEnter Student Name: ");
                    String name = sc.nextLine();

                    String enrollment;

                    while (true) {

                        System.out.print("Enter Enrollment Number (13 Characters): ");
                        enrollment = sc.nextLine();

                        if (enrollment.length() == 13 &&
                                enrollment.matches("[A-Za-z0-9]+")) {
                            break;
                        }

                        System.out.println(
                                "Invalid Enrollment Number! Must be exactly 13 characters.");
                    }

                    System.out.println("\nEnter Marks (0 - 100)");

                    int maths = getValidMarks(sc, "Maths");
                    int dsa = getValidMarks(sc, "DSA");
                    int dbms = getValidMarks(sc, "DBMS");
                    int os = getValidMarks(sc, "OS");
                    int cn = getValidMarks(sc, "CN");

                    students.add(new Student(
                            name, enrollment,
                            maths, dsa, dbms, os, cn));

                    System.out.println("\nRecord Added Successfully!");
                    break;

                case 2:

                    if (students.isEmpty()) {

                        System.out.println("\nNo Records Found!");

                    } else {

                        System.out.println("\n========== STUDENT RECORDS ==========");

                        for (Student s : students) {

                            System.out.println("\n------------------------------------");
                            System.out.println("Name       : " + s.name);
                            System.out.println("Enrollment : " + s.enrollment);

                            System.out.println("\nSubject Marks");
                            System.out.println("Maths : " + s.maths);
                            System.out.println("DSA   : " + s.dsa);
                            System.out.println("DBMS  : " + s.dbms);
                            System.out.println("OS    : " + s.os);
                            System.out.println("CN    : " + s.cn);

                            System.out.println("\nTotal   : " + s.getTotal());
                            System.out.printf("Average : %.2f\n", s.getAverage());
                            System.out.println("Highest : " + s.getHighest());
                            System.out.println("Lowest  : " + s.getLowest());
                            System.out.println("Grade   : " + s.getGrade());
                        }
                    }
                    break;

                case 3:

                    System.out.println(
                            "\nTotal Students Entered = " + students.size());
                    break;

                case 4:

                    System.out.println("\nThank You!");
                    break;

                default:

                    System.out.println("\nInvalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }

    // Method for validating marks
    public static int getValidMarks(Scanner sc, String subject) {

        int marks;

        while (true) {

            System.out.print(subject + " : ");
            marks = sc.nextInt();

            if (marks >= 0 && marks <= 100) {
                return marks;
            }

            System.out.println("Invalid Marks! Enter between 0 and 100.");
        }
    }
}
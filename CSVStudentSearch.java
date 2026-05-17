import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class CSVStudentSearch {

    // Student class
    static class Student {

        int id;
        String name;
        double gpa;
        String department;
        int year;

        public Student(int id, String name, double gpa, String department, int year) {
            this.id = id;
            this.name = name;
            this.gpa = gpa;
            this.department = department;
            this.year = year;
        }

        // Display student details
        public void display() {
            System.out.println("ID: " + id);
            System.out.println("Name: " + name);
            System.out.println("GPA: " + gpa);
            System.out.println("Department: " + department);
            System.out.println("Year: " + year);
        }
    }

    // Variable to store comparisons
    static int comparisons;

    // Linear search by ID
    public static Student searchById(ArrayList<Student> students, int keyId) {

        comparisons = 0;

        for (Student s : students) {

            comparisons++;

            if (s.id == keyId) {
                return s;
            }
        }

        return null;
    }

    // Linear search by Name
    public static Student searchByName(ArrayList<Student> students, String keyName) {

        comparisons = 0;

        for (Student s : students) {

            comparisons++;

            if (s.name.equalsIgnoreCase(keyName)) {
                return s;
            }
        }

        return null;
    }

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        String fileName = "students_assignment_data.csv";

        try {

            BufferedReader br = new BufferedReader(new FileReader(fileName));

            String line;

            // Skip header row
            br.readLine();

            // Read remaining lines
            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                double gpa = Double.parseDouble(data[2]);
                String department = data[3];
                int year = Integer.parseInt(data[4]);

                students.add(new Student(id, name, gpa, department, year));
            }

            br.close();

        } catch (IOException e) {

            System.out.println("Error reading file.");
            return;
        }

        // =========================
        // Search 1 - Beginning
        // =========================

        System.out.println("Search by ID: 1002");

        long start1 = System.nanoTime();

        Student result1 = searchById(students, 1002);

        long end1 = System.nanoTime();

        long duration1 = end1 - start1;

        if (result1 != null) {

            System.out.println("Record found:");
            result1.display();

        } else {

            System.out.println("Record not found.");
        }

        System.out.println("Comparisons made: " + comparisons);
        System.out.println("Time taken: " + duration1 + " ns");

        System.out.println("----------------------");

        // =========================
        // Search 2 - Middle
        // =========================

        System.out.println("Search by Name: Isatou");

        long start2 = System.nanoTime();

        Student result2 = searchByName(students, "Isatou");

        long end2 = System.nanoTime();

        long duration2 = end2 - start2;

        if (result2 != null) {

            System.out.println("Record found:");
            result2.display();

        } else {

            System.out.println("Record not found.");
        }

        System.out.println("Comparisons made: " + comparisons);
        System.out.println("Time taken: " + duration2 + " ns");

        System.out.println("----------------------");

        // =========================
        // Search 3 - End
        // =========================

        System.out.println("Search by ID: 1030");

        long start3 = System.nanoTime();

        Student result3 = searchById(students, 1030);

        long end3 = System.nanoTime();

        long duration3 = end3 - start3;

        if (result3 != null) {

            System.out.println("Record found:");
            result3.display();

        } else {

            System.out.println("Record not found.");
        }

        System.out.println("Comparisons made: " + comparisons);
        System.out.println("Time taken: " + duration3 + " ns");

        System.out.println("----------------------");

        // =========================
        // Search 4 - Not Found
        // =========================

        System.out.println("Search by Name: John");

        long start4 = System.nanoTime();

        Student result4 = searchByName(students, "John");

        long end4 = System.nanoTime();

        long duration4 = end4 - start4;

        if (result4 != null) {

            System.out.println("Record found:");
            result4.display();

        } else {

            System.out.println("Record not found.");
        }

        System.out.println("Comparisons made: " + comparisons);
        System.out.println("Time taken: " + duration4 + " ns");
    }
}
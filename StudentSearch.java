public class StudentSearch {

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

        // Method to display student details
        public void display() {
            System.out.println("ID: " + id);
            System.out.println("Name: " + name);
            System.out.println("GPA: " + gpa);
            System.out.println("Department: " + department);
            System.out.println("Year: " + year);
        }
    }

    // Linear search by ID
    public static Student searchById(Student[] students, int keyId) {

        int comparisons = 0;

        for (int i = 0; i < students.length; i++) {

            comparisons++;

            if (students[i].id == keyId) {
                System.out.println("Comparisons made: " + comparisons);
                return students[i];
            }
        }

        System.out.println("Comparisons made: " + comparisons);
        return null;
    }

    // Linear search by Name
    public static Student searchByName(Student[] students, String keyName) {

        int comparisons = 0;

        for (int i = 0; i < students.length; i++) {

            comparisons++;

            if (students[i].name.equalsIgnoreCase(keyName)) {
                System.out.println("Comparisons made: " + comparisons);
                return students[i];
            }
        }

        System.out.println("Comparisons made: " + comparisons);
        return null;
    }

    public static void main(String[] args) {

        // Create Student objects
        Student[] students = {

            new Student(101, "Alice", 3.8, "Computer Science", 2),
            new Student(102, "Bob", 3.2, "Information Systems", 1),
            new Student(103, "Charlie", 3.9, "Software Engineering", 3),
            new Student(104, "David", 2.9, "Computer Science", 2),
            new Student(105, "Emma", 3.5, "Networking", 4),
            new Student(106, "Fatou", 3.7, "Information Systems", 3),
            new Student(107, "James", 2.8, "Software Engineering", 1),
            new Student(108, "Sophia", 3.6, "Computer Science", 4)
        };

        // Successful search by ID
        System.out.println("Search by ID (Found)");
        Student result1 = searchById(students, 105);

        if (result1 != null) {
            result1.display();
        } else {
            System.out.println("Student not found.");
        }

        System.out.println("----------------------");

        // Unsuccessful search by ID
        System.out.println("Search by ID (Not Found)");
        Student result2 = searchById(students, 200);

        if (result2 != null) {
            result2.display();
        } else {
            System.out.println("Student not found.");
        }

        System.out.println("----------------------");

        // Successful search by Name
        System.out.println("Search by Name (Found)");
        Student result3 = searchByName(students, "Fatou");

        if (result3 != null) {
            result3.display();
        } else {
            System.out.println("Student not found.");
        }

        System.out.println("----------------------");

        // Unsuccessful search by Name
        System.out.println("Search by Name (Not Found)");
        Student result4 = searchByName(students, "Michael");

        if (result4 != null) {
            result4.display();
        } else {
            System.out.println("Student not found.");
        }
    }
}
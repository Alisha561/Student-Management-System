import java.util.*;

// =============================
//     CUSTOM EXCEPTION
// =============================
class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String message) {
        super(message);
    }
}

// =============================
//       LOADER THREAD
// =============================
class Loader implements Runnable {
    @Override
    public void run() {
        try {
            System.out.print("Loading");
            for (int i = 0; i < 5; i++) {
                Thread.sleep(500);
                System.out.print(".");
            }
            System.out.println();
        } catch (InterruptedException e) {
            System.out.println("Loading interrupted!");
        }
    }
}

// =============================
//     RECORD ACTIONS INTERFACE
// =============================
interface RecordActions {
    void addStudent();
    void viewStudent() throws StudentNotFoundException;
}

// =============================
//       STUDENT CLASS
// =============================
class Student {
    Integer rollNo;   // Wrapper Class
    String name;
    String email;
    String course;
    Double marks;     // Wrapper Class

    public Student(Integer rollNo, String name, String email, String course, Double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.email = email;
        this.course = course;
        this.marks = marks;
    }

    public void display() {
        System.out.println("\n--- Student Details ---");
        System.out.println("Roll No : " + rollNo);
        System.out.println("Name    : " + name);
        System.out.println("Email   : " + email);
        System.out.println("Course  : " + course);
        System.out.println("Marks   : " + marks);

        char grade;
        if (marks >= 90) grade = 'A';
        else if (marks >= 75) grade = 'B';
        else if (marks >= 60) grade = 'C';
        else grade = 'D';

        System.out.println("Grade   : " + grade);
    }
}

// =============================
//      STUDENT MANAGER
// =============================
class StudentManager implements RecordActions {

    Map<Integer, Student> records = new HashMap<>();
    Scanner sc = new Scanner(System.in);

    // --------------------------
    //     ADD STUDENT
    // --------------------------
    @Override
    public void addStudent() {
        try {
            System.out.print("Enter Roll No (Integer): ");
            Integer roll = Integer.valueOf(sc.nextInt()); // Wrapper class
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            if (name.isEmpty()) throw new IllegalArgumentException("Name cannot be empty!");

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Course: ");
            String course = sc.nextLine();
            if (course.isEmpty()) throw new IllegalArgumentException("Course cannot be empty!");

            System.out.print("Enter Marks (Double): ");
            Double marks = Double.valueOf(sc.nextDouble()); // Wrapper class

            if (marks < 0 || marks > 100)
                throw new IllegalArgumentException("Marks must be between 0 and 100!");

            Thread loader = new Thread(new Loader());
            loader.start();
            loader.join(); // Wait for loading to finish

            Student s = new Student(roll, name, email, course, marks);
            records.put(roll, s);

            System.out.println("Student added successfully!");

        } catch (InputMismatchException e) {
            System.out.println("Invalid input type!");
            sc.nextLine(); // Clear buffer
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InterruptedException e) {
            System.out.println("Thread error occurred.");
        }
        finally {
            System.out.println("Add Student operation completed.\n");
        }
    }

    // --------------------------
    //     VIEW STUDENT
    // --------------------------
    @Override
    public void viewStudent() throws StudentNotFoundException {
        try {
            System.out.print("Enter Roll Number to Search: ");
            Integer roll = Integer.valueOf(sc.nextInt());

            Thread loader = new Thread(new Loader());
            loader.start();
            loader.join();

            if (!records.containsKey(roll)) {
                throw new StudentNotFoundException("Student with Roll No " + roll + " not found!");
            }

            records.get(roll).display();

        } catch (InputMismatchException e) {
            System.out.println("Invalid roll number!");
            sc.nextLine();
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted!");
        }
        finally {
            System.out.println("View Student operation completed.\n");
        }
    }
}

// =============================
//            MAIN
// =============================
public class StudentManagementSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager sm = new StudentManager();

        int choice = 0;

        while (choice != 3) {
            System.out.println("===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Student");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        sm.addStudent();
                        break;

                    case 2:
                        sm.viewStudent();
                        break;

                    case 3:
                        System.out.println("Program execution completed.");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (Exception e) {
                System.out.println("Invalid input!");
                sc.nextLine();
            }
        }

        sc.close();
    }
}

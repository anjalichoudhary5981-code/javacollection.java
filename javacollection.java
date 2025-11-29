import java.io.*;
import java.util.*;

// Student Class
class Student {
    int rollNo;
    String name, email, course;
    double marks;

    public Student(int rollNo, String name, String email, String course, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.email = email;
        this.course = course;
        this.marks = marks;
    }

    public String getRecord() {
        return rollNo + "," + name + "," + email + "," + course + "," + marks;
    }

    @Override
    public String toString() {
        return "Roll No: " + rollNo + "\nName: " + name + "\nEmail: " + email +
               "\nCourse: " + course + "\nMarks: " + marks + "\n-----------------------";
    }
}

public class StudentManagementSystem {

    private static final String FILE_NAME = "students.txt";
    private static HashMap<Integer, Student> studentMap = new HashMap<>();

    public static void main(String[] args) {
        loadStudents();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Student Record Management =====");
            System.out.println("1. View all students");
            System.out.println("2. Add student");
            System.out.println("3. Sort students by marks");
            System.out.println("4. Read random record from file");
            System.out.println("5. Display file attributes");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear input

            switch (choice) {
                case 1 -> viewStudents();
                case 2 -> addStudent(scanner);
                case 3 -> sortStudents();
                case 4 -> readRandomRecord();
                case 5 -> displayFileAttributes();
                case 6 -> {
                    saveStudents();
                    System.out.println("Exiting application. Data saved.");
                    scanner.close();
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice, try again.");
            }
        }
    }

    // Load students from file
    private static void loadStudents() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                System.out.println("No existing records found. Starting fresh.");
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                int rollNo = Integer.parseInt(data[0]);
                String name = data[1];
                String email = data[2];
                String course = data[3];
                double marks = Double.parseDouble(data[4]);

                studentMap.put(rollNo, new Student(rollNo, name, email, course, marks));
            }
            br.close();
            System.out.println("Loaded " + studentMap.size() + " student records.");
        } catch (Exception e) {
            System.out.println("Error loading students: " + e.getMessage());
        }
    }

    // Save students to file
    private static void saveStudents() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME));
            for (Student s : studentMap.values()) {
                bw.write(s.getRecord());
                bw.newLine();
            }
            bw.close();
        } catch (Exception e) {
            System.out.println("Error saving students: " + e.getMessage());
        }
    }

    // View all students using Iterator
    private static void viewStudents() {
        if (studentMap.isEmpty()) {
            System.out.println("No records to display.");
            return;
        }

        Iterator<Student> iterator = studentMap.values().iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }

    // Add new student
    private static void addStudent(Scanner scanner) {
        try {
            System.out.print("Enter Roll No: ");
            int rollNo = scanner.nextInt();
            scanner.nextLine();

            if (studentMap.containsKey(rollNo)) {
                System.out.println("Student with this roll number already exists!");
                return;
            }

            System.out.print("Enter Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Email: ");
            String email = scanner.nextLine();

            System.out.print("Enter Course: ");
            String course = scanner.nextLine();

            System.out.print("Enter Marks: ");
            double marks = scanner.nextDouble();

            Student student = new Student(rollNo, name, email, course, marks);
            studentMap.put(rollNo, student);

            System.out.println("Student added successfully.");
        } catch (Exception e) {
            System.out.println("Invalid input. Try again.");
        }
    }

    // Sort students by marks using Comparator
    private static void sortStudents() {
        if (studentMap.isEmpty()) {
            System.out.println("No records to display.");
            return;
        }

        List<Student> studentList = new ArrayList<>(studentMap.values());
        studentList.sort(Comparator.comparingDouble(s -> s.marks));

        System.out.println("\n--- Students Sorted by Marks ---");
        for (Student s : studentList) {
            System.out.println(s);
        }
    }

    // Random access record reading
    private static void readRandomRecord() {
        try {
            RandomAccessFile raf = new RandomAccessFile(FILE_NAME, "r");

            long fileSize = raf.length();
            long randomPos = (long) (Math.random() * fileSize);
            raf.seek(randomPos);

            // Read complete record (move to next newline)
            raf.readLine();  // Skip partial line
            String record = raf.readLine();  // Read full record

            if (record != null) {
                System.out.println("Random Record Read: " + record);
            } else {
                System.out.println("No complete record found.");
            }

            raf.close();
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // Display file attributes
    private static void displayFileAttributes() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("File does not exist.");
            return;
        }

        System.out.println("\n--- File Attributes ---");
        System.out.println("File Name: " + file.getName());
        System.out.println("Absolute Path: " + file.getAbsolutePath());
        System.out.println("File Size: " + file.length() + " bytes");
        System.out.println("Readable: " + file.canRead());
        System.out.println("Writable: " + file.canWrite());
        System.out.println("Last Modified: " + new Date(file.lastModified()));
    }
}

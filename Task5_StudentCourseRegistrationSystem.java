import java.util.ArrayList;
import java.util.Scanner;

class Course {
    String code;
    String title;
    String description;
    int capacity;
    int registered = 0;
    String schedule;

    Course(String code, String title, String description,
           int capacity, String schedule) {

        this.code = code;
        this.title = title;
        this.description = description;
        this.capacity = capacity;
        this.schedule = schedule;
    }

    void display() {
        System.out.println(
            code + " - " + title +
            " | " + description +
            " | Schedule: " + schedule +
            " | Available slots: " +
            (capacity - registered)
        );
    }
}

class Student {
    String id;
    String name;
    ArrayList<Course> registeredCourses = new ArrayList<>();

    Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    boolean register(Course course) {

        if (registeredCourses.contains(course)) {
            return false;
        }

        if (course.registered >= course.capacity) {
            return false;
        }

        registeredCourses.add(course);
        course.registered++;

        return true;
    }

    boolean drop(Course course) {

        if (registeredCourses.remove(course)) {
            course.registered--;
            return true;
        }

        return false;
    }

    void showCourses() {
        System.out.println("\nRegistered Courses:");

        if (registeredCourses.isEmpty()) {
            System.out.println("No courses registered.");
            return;
        }

        for (Course course : registeredCourses) {
            System.out.println(
                course.code + " - " + course.title
            );
        }
    }
}

public class Task5_StudentCourseRegistrationSystem {

    static Course findCourse(ArrayList<Course> courses,
                             String code) {

        for (Course course : courses) {
            if (course.code.equalsIgnoreCase(code)) {
                return course;
            }
        }

        return null;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Course> courses = new ArrayList<>();

        courses.add(new Course(
            "CS101", "Java Programming",
            "Java Fundamentals", 2, "Monday 10 AM"
        ));

        courses.add(new Course(
            "CS102", "Database Systems",
            "Database Fundamentals", 2, "Tuesday 11 AM"
        ));

        courses.add(new Course(
            "CS103", "Web Development",
            "HTML CSS JavaScript", 3, "Wednesday 2 PM"
        ));

        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        Student student = new Student(id, name);

        int choice;

        do {
            System.out.println("\n===== COURSE REGISTRATION =====");
            System.out.println("1. View Courses");
            System.out.println("2. Register Course");
            System.out.println("3. Drop Course");
            System.out.println("4. View My Courses");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Enter a valid choice: ");
                sc.next();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Courses:");

                    for (Course course : courses) {
                        course.display();
                    }
                    break;

                case 2:
                    System.out.print("Enter Course Code: ");
                    String registerCode = sc.nextLine();

                    Course registerCourse =
                        findCourse(courses, registerCode);
                        if (registerCourse == null) {
                        System.out.println("Course not found!");

                    } else if (student.register(registerCourse)) {
                        System.out.println(
                            "Registration Successful!"
                        );

                    } else {
                        System.out.println(
                            "Already registered or no slots available!"
                        );
                    }
                    break;

                case 3:
                    System.out.print("Enter Course Code: ");
                    String dropCode = sc.nextLine();

                    Course dropCourse =
                        findCourse(courses, dropCode);

                    if (dropCourse == null) {
                        System.out.println("Course not found!");

                    } else if (student.drop(dropCourse)) {
                        System.out.println(
                            "Course dropped successfully!"
                        );

                    } else {
                        System.out.println(
                            "You are not registered for this course!"
                        );
                    }
                    break;

                case 4:
                    student.showCourses();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
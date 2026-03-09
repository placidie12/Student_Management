import Dao.CourseDAO;
import Dao.MarksDAO;
import Dao.StudentDAO;
import Model.Course;
import Model.Student;

import java.sql.Date;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        StudentDAO studentDAO = new StudentDAO();
        CourseDAO courseDAO = new CourseDAO();
        MarksDAO marksDAO = new MarksDAO();

        while(true){

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");

            System.out.println("1 Add Student");
            System.out.println("2 View Students");
            System.out.println("3 Delete Student");

            System.out.println("4 Add Course");
            System.out.println("5 View Courses");
            System.out.println("6 Delete Course");

            System.out.println("7 Add Mark");
            System.out.println("8 View Student Marks");
            System.out.println("9 Delete Mark");

            System.out.println("0 Exit");

            int choice = scanner.nextInt();

            switch(choice){

                case 1:

                    scanner.nextLine();

                    System.out.print("First name: ");
                    String fn = scanner.nextLine();

                    System.out.print("Last name: ");
                    String ln = scanner.nextLine();

                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    System.out.print("DOB (yyyy-mm-dd): ");
                    String dob = scanner.nextLine();

                    Student student = new Student(fn,ln,email, Date.valueOf(dob));

                    studentDAO.addStudent(student);

                    break;

                case 2:
                    studentDAO.getAllStudents();
                    break;

                case 3:

                    System.out.print("Student ID: ");
                    int id = scanner.nextInt();

                    studentDAO.deleteStudent(id);
                    break;

                case 4:

                    scanner.nextLine();

                    System.out.print("Course name: ");
                    String name = scanner.nextLine();

                    System.out.print("Description: ");
                    String desc = scanner.nextLine();

                    Course course = new Course(name,desc);

                    courseDAO.addCourse(course);

                    break;

                case 5:
                    courseDAO.getAllCourses();
                    break;

                case 6:

                    System.out.print("Course ID: ");
                    int cid = scanner.nextInt();

                    courseDAO.deleteCourse(cid);

                    break;

                case 7:

                    System.out.print("Student ID: ");
                    int sid = scanner.nextInt();

                    System.out.print("Course ID: ");
                    int coid = scanner.nextInt();

                    System.out.print("Marks: ");
                    float marks = scanner.nextFloat();

                    marksDAO.addMark(sid,coid,marks);

                    break;

                case 8:

                    System.out.print("Student ID: ");
                    int studentId = scanner.nextInt();

                    marksDAO.viewStudentMarks(studentId);

                    break;

                case 9:

                    System.out.print("Student ID: ");
                    int s = scanner.nextInt();

                    System.out.print("Course ID: ");
                    int c = scanner.nextInt();

                    marksDAO.deleteMark(s,c);

                    break;

                case 0:
                    System.exit(0);
            }
        }
    }
}
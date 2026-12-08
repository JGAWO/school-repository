package school;

import school.lecturer.Lecturer;
import school.student.Student;
import school.subject.Subject;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Main {
    static void main(String[] args) {

        Student student1 = new Student(1,"Kuba","Kuba");
        Student student2 = new Student(2,"Marta","Marta");
        Student student3 = new Student(3,"Kasia","Kasia");

        Lecturer adam = new Lecturer(1,"Adam","Adam");
        Lecturer monika = new Lecturer(2,"Monika","Monika");

        Subject mathematics = new Subject(1,"Mathematics");
        Subject computerScience = new Subject(2,"Computer Science");
        Subject physics = new Subject(3,"Physics");

        mathematics.addLecturer(adam);
        mathematics.addLecturer(monika);
        computerScience.addLecturer(adam);
        physics.addLecturer(monika);

        mathematics.addStudent(student1);
        mathematics.addStudent(student2);
        mathematics.addStudent(student3);
        computerScience.addStudent(student1);
        computerScience.addStudent(student2);
        physics.addStudent(student2);
        physics.addStudent(student3);

        adam.addGrade(student1,mathematics,3.5, LocalDate.of(2026,5,10));
        adam.addGrade(student2,computerScience,4.0, LocalDate.of(2026,4,12));
        monika.addGrade(student3,physics,5.0, LocalDate.of(2026,6,22));

        List<Student> students = List.of(student1, student2, student3);
        List<Lecturer> lecturers = List.of(adam, monika);
        List<Subject> subjects = List.of(mathematics, computerScience, physics);


        System.out.println("Students:");
        for (Student student : students) {
            System.out.println("Student:" + student.getName() + " " + student.getLastName() + "\n Subjects: \n" + student.getSubjects() + "\n Grades: " + student.getGrades());
        }
        System.out.println();
        System.out.println("Lecturers: ");
        for (Lecturer lecturer : lecturers) {
            System.out.println("Lecturer: " + lecturer.getLastName() + " " + lecturer.getLastName() + "\n Subjects: \n" + lecturer.getSubjects() + "\n given grades: " + lecturer.getGradesGiven());
        }

        System.out.println();
        System.out.println("Students attending classes mathematics: " + mathematics.getStudentList());
        System.out.println();

        try {
            mathematics.addLecturer(adam);
            System.out.println("TEST 1 FAILED: Expected exception.");
        } catch (IllegalStateException e) {
            System.out.println("TEST 1 PASSED: " + e.getMessage());
        }

        try {
            mathematics.addStudent(student1);
            System.out.println("TEST 2 FAILED: Expected exception.");
        } catch (IllegalStateException e) {
            System.out.println("TEST 2 PASSED: " + e.getMessage());
        }

        Subject chemistry = new Subject(4, "Chemistry");

        try {
            chemistry.addStudent(student1);
            System.out.println("TEST 3 FAILED: Expected exception.");
        } catch (IllegalStateException e) {
            System.out.println("TEST 3 PASSED: " + e.getMessage());
        }


    }
}

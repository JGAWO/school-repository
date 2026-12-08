package school.grade;

import school.lecturer.Lecturer;
import school.student.Student;
import school.subject.Subject;

import java.time.LocalDate;

public class Grade {
    //Pola: id, student (referencja do obiektu Student), subject (referencja do obiektu Subject),
    //lecturer (referencja do obiektu Lecturer), value (wartość oceny, np. 2.0 - 5.0), date (data wystawienia w formacie yyyy-MM-dd).
    private static int nextId = 1;

    private final int id;
    private final double value;
    private final LocalDate date;
    private final Student student;
    private final Subject subject;
    private final Lecturer lecturer;

    public Grade(Student student, Subject subject, Lecturer lecturer, double value, LocalDate date) {
        if (!(value >= 2.0 && value <= 5.0)) {
            throw new IllegalArgumentException("The value must be between 2 and 5");
        }
        if (student == null || subject == null || lecturer == null || date == null) {
            throw new IllegalArgumentException("Grade parameters cannot be null.");
        }
        this.id = nextId++;
        this.student = student;
        this.subject = subject;
        this.lecturer = lecturer;
        this.value = value;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public Student getStudent() {
        return student;
    }

    public Subject getSubject() {
        return subject;
    }

    public Lecturer getLecturer() {
        return lecturer;
    }

    public double getValue() {
        return value;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return subject.getName() + " " + value;
    }
}

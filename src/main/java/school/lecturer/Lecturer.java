package school.lecturer;

import school.grade.Grade;
import school.student.Student;
import school.subject.Subject;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Lecturer {
    //Pola: id, name (imię i nazwisko), lista przedmiotów (subjects), lista wystawionych ocen (gradesGiven).
    //Wykładowca może prowadzić wiele przedmiotów i wystawiać oceny różnym studentom.

    private final int id;
    private final String name;
    private final String lastName;

    private final List<Grade> gradesGiven = new ArrayList<>();
    private final List<Subject> subjects = new ArrayList<>();

    public Lecturer(int id, String name, String lastName) {
        this.id = id;
        this.name = name;
        this.lastName = lastName;
    }

    public void addGrade(Student student, Subject subject, double value, LocalDate date) {
        if (!subjects.contains(subject)) {
            throw new IllegalArgumentException("Lecturer does not teach this subject.");
        }
        if (!subject.getStudentList().contains(student)) {
            throw new IllegalArgumentException("Student is not enrolled in this subject.");
        }
        Grade grade = new Grade(student, subject, this, value, date);
        gradesGiven.add(grade);
        student.addGrade(grade);
    }


    public void addSubject(Subject subject) {
        if (subjects.contains(subject)) {
            throw new IllegalStateException("Lecturer already teaches this subject.");
        }
        subjects.add(subject);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLastName() {
        return lastName;
    }

    public List<Grade> getGradesGiven() {
        return new ArrayList<>(gradesGiven);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Lecturer lecturer = (Lecturer) o;
        return id == lecturer.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    public List<Subject> getSubjects() {
        return new ArrayList<>(subjects);

    }

    @Override
    public String toString() {
        return id + " " + name + " " + lastName;
    }
}

package school.student;

import school.grade.Grade;
import school.subject.Subject;

import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

public class Student {
    //Klasa Student:
    //Pola: id (unikalny identyfikator), name (imię i nazwisko), lista ocen (grades).
    private final int id;
    private final String name;
    private final String lastName;

    private final List<Grade> grades = new ArrayList<>();
    private final List<Subject> subjects = new ArrayList<>();

    public Student(int id, String name, String lastName) {
        this.id = id;
        this.name = name;
        this.lastName = lastName;
    }

    public void addGrade(Grade grade) {

        grades.add(grade);

    }

    public void addSubject (Subject subject) {
        if (subjects.contains(subject)) {
            throw new IllegalStateException("Student already has this subject");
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

    public List<Grade> getGrades() {
        return new ArrayList<>(grades);
    }

    public List<Subject> getSubjects() {
        return new ArrayList<>(subjects);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return id == student.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return id + " " + name + " " + lastName;
    }
}

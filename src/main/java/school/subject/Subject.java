package school.subject;

import school.lecturer.Lecturer;
import school.student.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Subject {
    //Pola: id, name (nazwa przedmiotu), lista wykładowców (lecturers), lista studentów (students).
    //Jeden przedmiot może być prowadzony przez wielu wykładowców i mieć wielu studentów.

    private final int id;
    private final String name;

    private final List<Lecturer> lecturerList = new ArrayList<>();
    private final List<Student> studentList = new ArrayList<>();

    public Subject(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void addLecturer(Lecturer lecturer) {
        if (lecturerList.contains(lecturer)) {
            throw new IllegalStateException("Lecturer list already has this lecturer");
        }
        lecturer.addSubject(this);
        lecturerList.add(lecturer);
    }

    public void addStudent(Student student) {
        if (studentList.contains(student)) {
            throw new IllegalStateException("Student list already has this student");
        }

        if (lecturerList.isEmpty()) {
            throw new IllegalStateException("Cannot add student: the subject has no lecturers.");
        }

        student.addSubject(this);
        studentList.add(student);

    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Lecturer> getLecturerList() {
        return new ArrayList<>(lecturerList);
    }

    public List<Student> getStudentList() {
        return new ArrayList<>(studentList);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Subject subject = (Subject) o;
        return id == subject.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return id + " " + name;
    }
}

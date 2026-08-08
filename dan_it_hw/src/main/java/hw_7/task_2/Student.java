package hw_7.task_2;

import java.util.List;
public class Student {

    private String name;
    private int age;
    private int id;
    private double gpa;

    public Student(String name, int age, int id, double gpa) {
        this.name = name;
        this.age = age;
        this.id = id;
        this.gpa = gpa;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", id=" + id +
                ", gpa=" + gpa +
                '}';
    }

    public List<Student> addStudent(List<Student> students, Student student) {
        students.add(student);
        return students;
    }



    public List<Student> removeStudentById(List<Student> students, int id) {

        students.removeIf(student -> student.getId() == id);

        return students;
    }



    public Student findStudentByName(List<Student> students, String name) {

        for (Student student : students) {
            if (student.getName().equals(name)) {
                return student;
            }
        }

        System.out.println("Студента з ім'ям " + name + " не знайдено");
        return null;
    }



    public void printAllStudents(List<Student> students) {

        for (Student student : students) {
            System.out.println(student);
        }
    }

}

package hw_7.task_2;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        Student student1 = new Student("Anatoliy", 19, 1, 189);
        Student student2 =  new Student("Tetyana", 19, 2, 167);
        Student student3 = new Student("Mykola", 19, 3, 182);
        Student student4 = new Student("Valeriya", 19,4, 198);
        Student student5 =new Student("Irina", 19, 5, 163);

        student1.addStudent(students, student1);
        student1.addStudent(students, student2);
        student1.addStudent(students, student3);
        student1.addStudent(students, student4);
        student1.addStudent(students, student5);

        System.out.println("All students:  ");
        student1.printAllStudents(students);

        System.out.println("Find a student: ");

        Student foundStudent = student1.findStudentByName(students, "Anatoliy");

        if (foundStudent != null) {
            System.out.println(foundStudent);
        }


        System.out.println("Dell student with id 3");

        student1.removeStudentById(students, 3);


        System.out.println("List after dell");

        student1.printAllStudents(students);




    }

}

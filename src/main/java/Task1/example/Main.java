package Task1.example;

import java.util.Arrays;

class Student {
    String name;
    int grade;

    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public int getGrade() {
        return grade;
    }

    public String toString() {
        return name + " (" + grade + ")";
    }
}

public class Main {
    public static void main(String[] args) {
        Student[] students = new Student[4];
        students[0] = new Student("Marta", 82);
        students[1] = new Student("Jonas", 95);
        students[2] = new Student("Ieva", 71);
        students[3] = new Student("Tomas", 88);

        Arrays.sort(students, (a, b) -> a.getName().compareTo(b.getName()));
        System.out.println("By name: " + Arrays.toString(students));

        Arrays.sort(students, (a, b) -> b.getGrade() - a.getGrade());
        System.out.println("By grade: " + Arrays.toString(students));
    }
}

package HomeWork.first_practice.student.mylab.control;

import HomeWork.first_practice.student.mylab.entity.Student;
import HomeWork.first_practice.student.mylab.exception.InvalidGradeException;

public class StudentTest {
    public static void main(String[] args) {
        try {
            Student student = new Student("202155053", "김민수", "컴퓨터공학", 3);
            System.out.println(student.getName() + " / " + student.getMajor() + " / " + student.getGrade() + "학년");

            System.out.println("5학년으로 변경");
            student.setGrade(5);
        } catch (InvalidGradeException e) {
            System.out.println(e.getMessage());
        }
    }
}

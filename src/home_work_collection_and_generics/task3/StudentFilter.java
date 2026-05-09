/**
 * @autor igorogadyarov
 * created 09.05.2026
 */
package home_work_collection_and_generics.task3;

import java.util.ArrayList;
import java.util.List;

/**
 * Создать класс Student, содержащий следующие характеристики – имя, группа, курс,
 * оценки по предметам. Создать коллекцию, содержащую объекты класса Student.
 * Написать метод, который удаляет студентов со средним баллом <3. Если средний
 * балл>=3, студент переводится на следующий курс. Дополнительно написать метод
 * printStudents(List<Student> students, int course), который получает список студентов и
 * номер курса. А также печатает на консоль имена тех студентов из списка, которые
 * обучаются на данном курсе.
 */
public class StudentFilter {
    public ArrayList<Student> creatStudentArrayList() {
        Student student1 = new Student("Igor", "12y5", 4, 4);
        Student student2 = new Student("Aleksey", "12y1", 2, 5);
        Student student3 = new Student("Mikhxail", "13e1", 3, 2);
        Student student4 = new Student("Dima", "12y5", 3, 5);
        Student student5 = new Student("Sergey", "12y5", 3, 2);
        ArrayList<Student> studentArrayList = new ArrayList<>();
        studentArrayList.add(student1);
        studentArrayList.add(student2);
        studentArrayList.add(student3);
        studentArrayList.add(student4);
        studentArrayList.add(student5);
        return studentArrayList;
    }

    public ArrayList<Student> filter() {
        StudentFilter studentFilter = new StudentFilter();
        ArrayList<Student> newStudentArray = new ArrayList<>();
        System.out.println("Отфильтрованные");
        for (Student student : studentFilter.creatStudentArrayList()) {
            if (student.getGrades() >= 3) {
                if (student.getCourse() <= 5) {
                    student.setCourse(student.getCourse() + 1);
                }
                newStudentArray.add(student);
            }
        }
        return newStudentArray;
    }

    public void printStudents(List<Student> students, int course) {
        ArrayList<Student> studentArrayList = new ArrayList<>();
        int i = 0;
        System.out.println("Студенты учащиеся на 3-ем курсе");
        for (Student student : students) {
            if (student.getCourse() == course) {
                studentArrayList.add(student);
                if (i < 4) {
                    i++;
                    System.out.println(student);
                }
            }
        }
    }
}

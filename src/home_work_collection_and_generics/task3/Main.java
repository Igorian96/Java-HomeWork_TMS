/**
 * @autor igorogadyarov
 * created 09.05.2026
 */
package home_work_collection_and_generics.task3;

public class Main {
    public static void main(String[] args) {
        StudentFilter studentFilter = new StudentFilter();
        studentFilter.printStudents(studentFilter.creatStudentArrayList(), 3);
        System.out.println(studentFilter.filter());

    }
}

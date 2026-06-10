import java.util.ArrayList;

class ResultService implements ExamOperations {

    private ArrayList<Student> students = new ArrayList<>();

    @Override
    public void addStudent(Student student) {

        students.add(student);

        System.out.println("Student Added Successfully!");

    }

    @Override
    public void viewStudents() {

        if (students.isEmpty()) {

            System.out.println("No Students Found");

        } else {

            for (Student s : students) {

                System.out.println("----------------");

                s.displayDetails();

            }

        }

    }

    @Override
    public void searchStudent(long rollNo) {

        boolean found = false;

        for (Student s : students) {

            if (s.getRollNo() == rollNo) {

                System.out.println("Student Found");

                s.displayDetails();

                found = true;

                break;

            }

        }

        if (!found) {

            System.out.println("Student Not Found");

        }

    }

}
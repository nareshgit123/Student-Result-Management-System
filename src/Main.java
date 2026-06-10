import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ExamOperations service = new ResultService();

        while (true) {

            System.out.println();
            System.out.println("===== STUDENT RESULT SYSTEM =====");

            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    try {

                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();

                        System.out.print("Enter Roll Number: ");
                        long roll = sc.nextLong();

                        sc.nextLine();

                        System.out.print("Enter Department: ");
                        String dept = sc.nextLine();

                        System.out.print("Enter Mark 1: ");
                        int m1 = sc.nextInt();

                        System.out.print("Enter Mark 2: ");
                        int m2 = sc.nextInt();

                        System.out.print("Enter Mark 3: ");
                        int m3 = sc.nextInt();

                        Student student = new Student(
                                name,
                                age,
                                roll,
                                dept);

                        Result result = new Result(
                                m1,
                                m2,
                                m3);

                        student.setResult(result);

                        service.addStudent(student);

                    } catch (InvalidMarksException e) {

                        System.out.println(
                                e.getMessage());

                    }

                    break;

                case 2:

                    service.viewStudents();

                    break;

                case 3:

                    System.out.print("Enter Roll Number: ");

                    long searchRoll = sc.nextLong();

                    service.searchStudent(searchRoll);

                    break;

                case 4:

                    System.out.println("Thank You");

                    System.exit(0);

                    break;

                default:

                    System.out.println(
                            "Invalid Choice");

            }

        }

    }

}
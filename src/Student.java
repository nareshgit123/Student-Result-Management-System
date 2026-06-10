class Student extends Person {

    private long rollNo;
    private String department;
    private Result result;

    Student(String name, int age, long rollNo, String department) {

        super(name, age);

        this.rollNo = rollNo;
        this.department = department;
    }

    public long getRollNo() {

        return rollNo;
    }

    public String getDepartment() {

        return department;
    }

    public void setResult(Result result) {

        this.result = result;
    }

    public Result getResult() {

        return result;
    }

    @Override
    void displayDetails() {

        System.out.println("Name : " + getName());
        System.out.println("Age : " + getAge());
        System.out.println("Roll No : " + rollNo);
        System.out.println("Department : " + department);

        if (result != null) {

            result.displayResult();

        }
    }

}
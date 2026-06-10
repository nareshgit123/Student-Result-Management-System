class Result {

    private int mark1;
    private int mark2;
    private int mark3;

    Result(int mark1, int mark2, int mark3) throws InvalidMarksException {

        if (mark1 < 0 || mark1 > 100 ||
                mark2 < 0 || mark2 > 100 ||
                mark3 < 0 || mark3 > 100) {

            throw new InvalidMarksException(
                    "Marks must be between 0 and 100");

        }

        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;

    }

    public int calculateTotal() {

        return mark1 + mark2 + mark3;

    }

    public double calculatePercentage() {

        return calculateTotal() / 3.0;

    }

    public String calculateGrade() {

        double percentage = calculatePercentage();

        if (percentage >= 90) {

            return "A";

        } else if (percentage >= 75) {

            return "B";

        } else if (percentage >= 60) {

            return "C";

        } else if (percentage >= 40) {

            return "D";

        } else {

            return "FAIL";

        }

    }

    void displayResult() {

        System.out.println("Mark 1 : " + mark1);
        System.out.println("Mark 2 : " + mark2);
        System.out.println("Mark 3 : " + mark3);

        System.out.println("Total : " + calculateTotal());

        System.out.println(
                "Percentage : " + calculatePercentage());

        System.out.println(
                "Grade : " + calculateGrade());

    }

}
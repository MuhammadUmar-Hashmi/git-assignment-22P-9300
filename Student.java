public class Student {
    private final String name;
    private final String rollNumber;
    private final double[] marks;

    public Student(String name, String rollNumber, double[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    public double average() {
        if (marks.length == 0) {
            return 0;
        }

        double total = 0;
        for (double mark : marks) {
            total += mark;
        }
        return total / marks.length;
    }

    public String grade() {
        double studentAverage = average();
        if (studentAverage >= 80) {
            return "A";
        }
        if (studentAverage >= 70) {
            return "B";
        }
        if (studentAverage >= 60) {
            return "C";
        }
        return "F";
    }
}

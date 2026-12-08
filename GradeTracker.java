public class GradeTracker {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Muhammad Umar", "22P-9300", new double[] {88, 91, 84}),
            new Student("Student Two", "22P-9301", new double[] {76, 82, 79}),
            new Student("Student Three", "22P-9302", new double[] {93, 89, 96})
        };

        for (Student student : students) {
            System.out.printf("Average: %.2f%n", student.average());
        }
    }
}

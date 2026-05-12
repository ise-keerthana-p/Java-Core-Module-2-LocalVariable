/*
 * Local Variable in Java:
 * Local variables are variables declared inside methods,
 * constructors, or blocks.
 *
 * They can be accessed only within that method or block.
 */

public class LocalVariable {
    // Method demonstrating local variables
    public void studentDetails() {

        // Local Variables
        int studentId = 101;
        String studentName = "Abhishek";
        double studentMarks = 85.5;

        // Displaying local variables
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Student Marks: " + studentMarks);
    }

    public static void main(String[] args) {
        // Creating object
        LocalVariable obj = new LocalVariable();
        // Calling method
        obj.studentDetails();
    }
}
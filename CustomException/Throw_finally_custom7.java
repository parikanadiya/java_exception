//without throws
class LowAttendanceException extends Exception {
    public LowAttendanceException(String msg) {
        super(msg);
    }
}

class Student {
    public void checkEligibility(double attendance) throws LowAttendanceException {

        if (attendance < 75) {
            throw new LowAttendanceException(
                "Attendance is below 75%. Not eligible for exam."
            );
        }

        System.out.println("Student is eligible for the exam");
    }
}

public class Throw_finally_custom7 {
    public static void main(String[] args) {

        Student s = new Student();

        try {
            double attendance1 = 80;
            double attendance2 = 60;

            System.out.println("Checking student 1:");
            s.checkEligibility(attendance1);

            System.out.println("\nChecking student 2:");
            s.checkEligibility(attendance2);

        } catch (LowAttendanceException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
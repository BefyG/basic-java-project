
public class App {

    public static void main(String[] args) {

        // 1. Variables and Data Types
        String studentName = "Befon";
        int age = 19;
        double marks = 85.5;
        char grade = 'A';
        boolean isEnrolled = true;

        System.out.println("===== STUDENT INFORMATION =====");
        System.out.println("Name: " + studentName);
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
        System.out.println("Enrolled: " + isEnrolled);

        // 2. Arithmetic Operators
        int a = 20;
        int b = 10;

        System.out.println("\n===== ARITHMETIC OPERATORS =====");
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));

        // 3. Conditional Statements
        System.out.println("\n===== CONDITIONAL STATEMENTS =====");

        if (marks >= 70) {
            System.out.println("Excellent performance");
        } else if (marks >= 40) {
            System.out.println("You have passed");
        } else {
            System.out.println("You have failed");
        }

        // 4. Switch Statement
        int day = 2;

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            default:
                System.out.println("Other day");
        }

        // 5. For Loop
        System.out.println("\n===== FOR LOOP =====");

        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

        // 6. While Loop
        System.out.println("\n===== WHILE LOOP =====");

        int count = 1;

        while (count <= 5) {
            System.out.println(count);
            count++;
        }

        // 7. Do-While Loop
        System.out.println("\n===== DO-WHILE LOOP =====");

        int number = 1;

        do {
            System.out.println(number);
            number++;
        } while (number <= 5);

        // 8. Arrays
        System.out.println("\n===== ARRAYS =====");

        int[] scores = {75, 80, 65, 90, 85};

        for (int score : scores) {
            System.out.println(score);
        }

        System.out.println("\n===== END OF PROGRAM =====");
    }
}

import java.util.Scanner;

public class ScoringSystem{
    public static void main(String[] args) {
 
        // input scores
        Scanner sc = new Scanner(System.in);

        System.out.print("Hello! Please enter student's name: ");
        String studentName = sc.nextLine();

        System.out.print("Enter attendance score: ");
        int att = sc.nextInt();

        System.out.print("Enter Quiz Score: ");
        int quiz = sc.nextInt();

        System.out.print("Enter Mid-terms Score:");
        int midterm = sc.nextInt();

        System.out.print("Enter Participation Score:");
        int participation = sc.nextInt();

        System.out.print("Enter Final Exam Score:");
        int finalExam = sc.nextInt();

        // scoring
        int score = att * 10 / 100 + quiz * 20 / 100 + midterm * 25 / 100 + participation * 15 / 100
                + finalExam * 30 / 100;

        // determine grade
        char grade;
        if (score > 84) {
            grade = 'A';
        } else if (score > 74) {
            grade = 'B';
        } else if (score > 59) {
            grade = 'C';
        } else if (score > 54) {
            grade = 'D';
        } else {
            grade = 'E';
        }

        // results
        System.out.print("\nHello, " + studentName + "! \nHere is your Final Score and Grade!");
        System.out.print("\nFinal Score: " + score);
        System.out.print("\nGrade: " + grade);

        sc.close();

    }
}

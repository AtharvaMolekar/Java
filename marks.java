import java.util.Scanner;

public class marks
{
    public static void main(String[] args) {

       Scanner sc = new Scanner(System.in);

        System.out.print("Enter your marks: ");
        int marks = sc.nextInt();

        if (marks >= 75 && marks <= 100) {
            System.out.println("Grade A - Excellent");
        }
        else if (marks >= 50 && marks < 75) {
            System.out.println("Grade B - Good");
        }
        else if (marks >= 0 && marks < 50) {
            System.out.println("Grade C - Needs Improvement");
        }
        else {
            System.out.println("Invalid Marks!");
        }

        sc.close();
    }
}


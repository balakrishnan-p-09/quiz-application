import java.util.Scanner;
import java.util.Random;

public class Main {
    static String[] questions = {
        "1. Capital of India?", "2. 5 + 5 =?", "3. Java is ___ language"
    };
    static String[][] options = {
        {"1.Delhi", "2.Mumbai", "3.Chennai", "4.Kolkata"},
        {"1.8", "2.10", "3.12", "4.15"},
        {"1.Procedural", "2.OOP", "3.Functional", "4.Logic"}
    };
    static int[] answers = {1, 2, 2}; 

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int score = 0;
        Random rand = new Random();

        System.out.println("----- WELCOME TO QUIZ -----");

        for(int i=0; i<questions.length; i++) {
            System.out.println("\n" + questions[i]);
            for(String opt : options[i]) System.out.println(opt);
            System.out.print("Your Answer: ");
            int ans = sc.nextInt();

            if(ans == answers[i]) {
                score++;
                System.out.println("Correct!");
            } else {
                System.out.println("Wrong! Correct: " + answers[i]);
            }
        }

        double percentage = (score * 100.0) / questions.length;
        System.out.println("\n----- RESULT -----");
        System.out.println("Score: " + score + "/" + questions.length);
        System.out.println("Percentage: " + percentage + "%");

        if(percentage >= 80) System.out.println("Grade: A");
        else if(percentage >= 60) System.out.println("Grade: B");
        else System.out.println("Grade: C");

        sc.close();
    }
}

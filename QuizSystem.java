import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

// Class to represent a single Question
class Question {
    String questionText;
    String[] options;
    int correctOptionIndex; // 1-based index (e.g., 1 for A, 2 for B)

    public Question(String questionText, String[] options, int correctOptionIndex) {
        this.questionText = questionText;
        this.options = options;
        this.correctOptionIndex = correctOptionIndex;
    }

    public boolean checkAnswer(int userAnswer) {
        return userAnswer == correctOptionIndex;
    }
}

// Main Class
public class QuizSystem {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Question> quiz = new ArrayList<>();
        int score = 0;

        // --- 1. Setup Questions ---
        // You can add as many questions as you like here
        quiz.add(new Question(
            "What is the default value of a boolean variable in Java?",
            new String[]{"true", "false", "null", "0"},
            2 // Answer is 'false' (Option 2)
        ));

        quiz.add(new Question(
            "Which of these is NOT a primitive data type?",
            new String[]{"int", "float", "String", "char"},
            3 // Answer is 'String' (Option 3)
        ));

        quiz.add(new Question(
            "What is the size of an int variable?",
            new String[]{"8 bit", "16 bit", "32 bit", "64 bit"},
            3 // Answer is '32 bit' (Option 3)
        ));

        // --- 2. Start the Quiz ---
        System.out.println("Welcome to the Java Quiz System!");
        System.out.println("--------------------------------");

        for (int i = 0; i < quiz.size(); i++) {
            Question q = quiz.get(i);
            System.out.println("\nQuestion " + (i + 1) + ": " + q.questionText);
            
            // Print options
            for (int j = 0; j < q.options.length; j++) {
                System.out.println((j + 1) + ". " + q.options[j]);
            }

            // Get user input
            System.out.print("Enter your choice (1-4): ");
            int userChoice = -1;
            
            try {
                userChoice = scanner.nextInt();
            } catch (Exception e) {
                scanner.next(); // Clear invalid input
            }

            // Check answer
            if (q.checkAnswer(userChoice)) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong! The correct answer was option " + q.correctOptionIndex);
            }
        }

        // --- 3. Final Result ---
        System.out.println("\n--------------------------------");
        System.out.println("Quiz Finished!");
        System.out.println("Your Score: " + score + "/" + quiz.size());
        
        double percentage = ((double) score / quiz.size()) * 100;
        if (percentage >= 50) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }
        
        scanner.close();
    }
}
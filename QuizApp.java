import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class QuizApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(" Welcome to the Java Quiz App!");
        System.out.print("Please enter your name: ");
        String userName = scanner.nextLine();

        boolean playAgain;

        do {
            System.out.println("\nHello " + userName + "! Let's begin the quiz.\n");

        
            String[] questions = {
                "What is the capital of France?",
                "Which language is used for Android development?",
                "What does HTML stand for?",
                "Which company developed Java?",
                "What is the extension of a Java compiled file?"
            };

            String[][] options = {
                {"Berlin", "Madrid", "Paris", "London"},
                {"Swift", "Kotlin", "C#", "PHP"},
                {"Hyperlinks and Text Markup Language", "Home Tool Markup Language", "HyperText Markup Language", "HighText Machine Language"},
                {"Apple", "Sun Microsystems", "Microsoft", "Google"},
                {".java", ".class", ".exe", ".jar"}
            };

            String[] answers = {"Paris", "Kotlin", "HyperText Markup Language", "Sun Microsystems", ".class"};

            String[] explanations = {
                "Paris is the capital and most populous city of France.",
                "Kotlin is the preferred official language for Android app development.",
                "HTML stands for HyperText Markup Language.",
                "Java was originally developed by Sun Microsystems in 1995.",
                ".class files are the compiled bytecode version of Java programs."
            };

            int score = 0;

            LocalDateTime startTime = LocalDateTime.now();

            List<Integer> indices = new ArrayList<>();
            for (int i = 0; i < questions.length; i++) indices.add(i);
            Collections.shuffle(indices);

            for (int i = 0; i < questions.length; i++) {
                int index = indices.get(i);

                System.out.println("\nQuestion " + (i + 1) + ": " + questions[index]);
                for (int j = 0; j < options[index].length; j++) {
                    System.out.println((j + 1) + ". " + options[index][j]);
                }

                System.out.print("Enter your choice (1-4): ");
                int choice;
                while (!scanner.hasNextInt()) {
                    System.out.print("Invalid input. Please enter a number (1-4): ");
                    scanner.next();
                }
                choice = scanner.nextInt();

                if (choice >= 1 && choice <= 4) {
                    String selected = options[index][choice - 1];
                    if (selected.equalsIgnoreCase(answers[index])) {
                        System.out.println(" Correct!");
                        score++;
                    } else {
                        System.out.println("Incorrect! The correct answer is: " + answers[index]);
                    }
                    System.out.println("ℹ " + explanations[index]);
                } else {
                    System.out.println(" Invalid choice. Skipping question.");
                }
            }

            LocalDateTime endTime = LocalDateTime.now();
            Duration duration = Duration.between(startTime, endTime);

            System.out.println("\n🎓 Quiz Completed!");
            System.out.println(userName + ", your final score is: " + score + " out of " + questions.length);

            double percentage = ((double) score / questions.length) * 100;
            System.out.printf("Percentage: %.2f%%\n", percentage);

            if (score == questions.length) {
                System.out.println(" Excellent! You got all answers right!");
            } else if (percentage >= 60) {
                System.out.println(" Good job! You passed the quiz.");
            } else {
                System.out.println(" Keep practicing! Better luck next time.");
            }

            System.out.println(" Total time taken: " + duration.getSeconds() + " seconds");

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
            System.out.println(" Quiz completed at: " + endTime.format(formatter));

            System.out.print("\nWould you like to try the quiz again? (yes/no): ");
            scanner.nextLine(); 
            playAgain = scanner.nextLine().equalsIgnoreCase("yes");

        } while (playAgain);

        System.out.println("\n Thank you for playing, " + userName + "! Goodbye.");
        scanner.close();
    }
}

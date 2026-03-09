import java.util.Random;
import java.util.Scanner;

public class TypeRace {
    private static String[] words = {"java", "code", "program", "keyboard", "terminal", 
                                    "compile", "syntax", "variable", "method", "object"};
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        System.out.println("=== TYPING GAME ===");
        System.out.println("Type the words correctly. Press Enter after each word.");
        System.out.println("Ready? Press Enter to start!");
        scanner.nextLine();
        
        int score = 0;
        int totalWords = 5; // How many words in this round
        
        for (int i = 1; i <= totalWords; i++) {
            // Pick random word
            String word = words[random.nextInt(words.length)];
            
            // Show word
            System.out.println("\n[" + i + "/" + totalWords + "] Type this: " + word);
            
            // Get user input
            long startTime = System.currentTimeMillis();
            String input = scanner.nextLine();
            long endTime = System.currentTimeMillis();
            
            // Check if correct
            if (input.equalsIgnoreCase(word)) {
                long timeTaken = endTime - startTime;
                int points = (int)(1000 / (timeTaken + 1)); // Faster = more points
                score += Math.max(points, 10); // Minimum 10 points
                System.out.println("✓ Correct! +" + points + " points (" + timeTaken + "ms)");
            } else {
                System.out.println("✗ Wrong! The word was: " + word);
            }
            
            System.out.println("Score: " + score);
        }
        
        System.out.println("\n=== GAME OVER ===");
        System.out.println("Final Score: " + score);
        scanner.close();
    }
}
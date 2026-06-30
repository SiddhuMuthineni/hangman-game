import java.util.HashMap;
import java.util.Scanner;

public class Hangman {

    public static void main(String[] args) {
        
        String[] words = {"java", "hashmap", "developer", "github", "linkedin"};
        String wordToGuess = words[2]; // pick "developer" for this run

        
        HashMap<Character, Boolean> guessedLetters = new HashMap<>();
        for (char c : wordToGuess.toCharArray()) {
            guessedLetters.put(c, false); // false = not guessed yet
        }

        Scanner sc = new Scanner(System.in);
        int attemptsLeft = 6;
        boolean wordGuessed = false;

        System.out.println("Welcome to Hangman! Word length: " + wordToGuess.length());

        
        while (attemptsLeft > 0 && !wordGuessed) {
            // Show current progress
            StringBuilder display = new StringBuilder();
            for (char c : wordToGuess.toCharArray()) {
                if (guessedLetters.get(c)) {
                    display.append(c);
                } else {
                    display.append("_");
                }
                display.append(" ");
            }
            System.out.println("\nWord: " + display.toString());
            System.out.println("Attempts left: " + attemptsLeft);
            System.out.print("Guess a letter: ");
            char guess = sc.next().toLowerCase().charAt(0);

            if (guessedLetters.containsKey(guess)) {
                if (guessedLetters.get(guess)) {
                    System.out.println("You already guessed that letter!");
                } else {
                    guessedLetters.put(guess, true);
                    System.out.println("Correct!");
                }
            } else {
                attemptsLeft--;
                System.out.println("Wrong guess!");
            }

            // Step 4: Check if all letters guessed
            wordGuessed = true;
            for (boolean found : guessedLetters.values()) {
                if (!found) {
                    wordGuessed = false;
                    break;
                }
            }
        }

        
        if (wordGuessed) {
            System.out.println("\nCongratulations! You guessed the word: " + wordToGuess);
        } else {
            System.out.println("\nGame over! The word was: " + wordToGuess);
        }

        sc.close();
    }
}
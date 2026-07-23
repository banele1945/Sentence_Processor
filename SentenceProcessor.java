
package sentenceprocessor;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.StringTokenizer;

public class SentenceProcessor {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = scanner.nextLine();
        
        // Tokenize the sentence and capitalize each word
        ArrayList<String> words = new ArrayList<>();
        StringTokenizer tokenizer = new StringTokenizer(sentence);
        
        int vowelCount = 0;
        
        while (tokenizer.hasMoreTokens()) {
            String word = tokenizer.nextToken();
            word = capitalizeFirstLetter(word);
            words.add(word);
            System.out.println(word); // Print each word on a new line
            
            // Check if the word starts with a vowel
            if (startsWithVowel(word)) {
                vowelCount++;
            }
        }
        
        // Number of words in the sentence
        int wordCount = words.size();
        
        System.out.println("\nNumber of words: " + wordCount);
        System.out.println("Number of words starting with a vowel: " + vowelCount);
        
        // Write the results to a file
        writeResultsToFile(words, wordCount, vowelCount);
        
        scanner.close();
    }
    
    // Capitalize the first letter of each word
    private static String capitalizeFirstLetter(String word) {
        if (word == null || word.isEmpty()) {
            return word;
        }
        return word.substring(0, 1).toUpperCase() + word.substring(1);
    }

    // Check if a word starts with a vowel
    private static boolean startsWithVowel(String word) {
        char firstChar = Character.toLowerCase(word.charAt(0));
        return firstChar == 'a' || firstChar == 'e' || firstChar == 'i' || firstChar == 'o' || firstChar == 'u';
    }
    
    // Write results to a text file
    private static void writeResultsToFile(ArrayList<String> words, int wordCount, int vowelCount) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("SentenceResults.txt"))) {
            writer.write("Words in the sentence:\n");
            for (String word : words) {
                writer.write(word + "\n");
            }
            writer.write("\nNumber of words: " + wordCount + "\n");
            writer.write("Number of words starting with a vowel: " + vowelCount + "\n");
            System.out.println("\nResults written to SentenceResults.txt");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}


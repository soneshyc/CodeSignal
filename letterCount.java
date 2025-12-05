package CodeSignal;
import java.util.HashMap;

public class letterCount {
    // Function to count the frequency of each letter in a given sentence
    public static HashMap<Character, Integer> countLetterFrequency(String sentence) {
        HashMap<Character, Integer> letterCount = new HashMap<>();
        for (char letter : sentence.toCharArray()) {
            if(Character.isLetter(letter)) {
                letter = Character.toUpperCase(letter);
                letterCount.put(letter, letterCount.getOrDefault(letter, 0) + 1);
            }
        }
        return letterCount;
    }

    public static void main(String[] args) {
        String sentence = "Once upon a time in a faraway library";
        HashMap<Character, Integer> letterCount = countLetterFrequency(sentence);
        for (Character key : letterCount.keySet()) {
            System.out.println(key + ": " + letterCount.get(key));
        }
    }
}

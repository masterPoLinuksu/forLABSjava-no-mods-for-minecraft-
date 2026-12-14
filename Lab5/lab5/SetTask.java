package lab5;
import com.sun.source.tree.Tree;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class SetTask {
    public static Set<Character> findLetters(String filename) throws FileNotFoundException {
        String consonants = "бвгджзйлмнр";

        Set<Character> seen = new HashSet<>();
        Set<Character> result = new TreeSet<>();

        Scanner scanner = new Scanner(new File(filename), "UTF-8");
        scanner.useDelimiter("[^а-яА-ЯёЁ]+");

        while (scanner.hasNext()) {
            String word = scanner.next().toLowerCase();
            Set<Character> wordLetters = new HashSet<>();

            for (char letter : word.toCharArray()) {
                if (consonants.indexOf(letter) != -1) {
                    wordLetters.add(letter);
                }
            }
            for (Character letter : wordLetters) {
                if (seen.contains(letter)) {
                    result.add(letter);
                }
                seen.add(letter);
            }
        }
        scanner.close();
        return result;
    }

}
